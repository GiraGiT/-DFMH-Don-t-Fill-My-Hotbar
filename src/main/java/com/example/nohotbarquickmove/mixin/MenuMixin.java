package com.example.nohotbarquickmove.mixin;

import com.example.nohotbarquickmove.PlayerSettings;
import com.example.nohotbarquickmove.QuickMoveState;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.InventoryMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractContainerMenu.class)
public abstract class MenuMixin {

    @Inject(method = "clicked", at = @At("HEAD"))
    private void nhqm$clickBegin(int slotId, int button, ClickType clickType, Player player,
                                 CallbackInfo ci) {
        QuickMoveState.CLICK.set(clickType == ClickType.QUICK_MOVE
                && !((Object) this instanceof InventoryMenu)
                && PlayerSettings.quickMoveEnabled(player));
    }

    @Inject(method = "clicked", at = @At("RETURN"))
    private void nhqm$clickEnd(int slotId, int button, ClickType clickType, Player player,
                               CallbackInfo ci) {
        QuickMoveState.CLICK.set(false);
    }
}