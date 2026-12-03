package com.example.nohotbarquickmove;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@Mod(NoHotbarQuickMove.MOD_ID)
public class NoHotbarQuickMove {
    public static final String MOD_ID = "nohotbarquickmove";

    public NoHotbarQuickMove(IEventBus modBus) {
        modBus.addListener(this::registerPayloads);
        NeoForge.EVENT_BUS.addListener(this::onLogout);
    }

    private void registerPayloads(RegisterPayloadHandlersEvent event) {
        // optional(): игроки без мода всё равно смогут зайти на сервер
        PayloadRegistrar registrar = event.registrar("1").optional();
        registrar.playToServer(SettingsPayload.TYPE, SettingsPayload.CODEC,
                (payload, ctx) -> PlayerSettings.set(
                        ctx.player().getUUID(), payload.quickMove(), payload.pickup()));
    }

    private void onLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        PlayerSettings.remove(event.getEntity().getUUID());
    }
}