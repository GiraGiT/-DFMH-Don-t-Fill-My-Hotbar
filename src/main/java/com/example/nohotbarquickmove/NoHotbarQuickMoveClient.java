package com.example.nohotbarquickmove;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.network.PacketDistributor;

@Mod(value = NoHotbarQuickMove.MOD_ID, dist = Dist.CLIENT)
public class NoHotbarQuickMoveClient {
    private PlayerSettings.Settings lastSent = null;
    private int ticks = 0;

    public NoHotbarQuickMoveClient(ModContainer container) {
        container.registerConfig(ModConfig.Type.CLIENT, Config.SPEC);
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        PlayerSettings.LOCAL = () -> new PlayerSettings.Settings(
                Config.QUICK_MOVE.get(), Config.PICKUP.get());
        NeoForge.EVENT_BUS.addListener(this::onLogin);
        NeoForge.EVENT_BUS.addListener(this::onTick);
    }

    private void onLogin(ClientPlayerNetworkEvent.LoggingIn event) {
        lastSent = null; // при каждом входе отправляем настройки заново
        ticks = 19;
    }

    private void onTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        var connection = mc.getConnection();
        if (mc.player == null || connection == null || !Config.SPEC.isLoaded()) {
            return;
        }
        if (++ticks < 20) {
            return;
        }
        ticks = 0;
        PlayerSettings.Settings current = PlayerSettings.LOCAL.get();
        if (current.equals(lastSent)) {
            return;
        }
        if (!connection.hasChannel(SettingsPayload.TYPE)) {
            return; // на сервере нет мода
        }
        PacketDistributor.sendToServer(new SettingsPayload(current.quickMove(), current.pickup()));
        lastSent = current;
    }
}