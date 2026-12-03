package com.example.nohotbarquickmove.mixin;

import com.example.nohotbarquickmove.PlayerSettings;
import net.minecraft.world.entity.player.Inventory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Inventory.class)
public abstract class InventoryMixin {

    @Inject(method = "getFreeSlot", at = @At("HEAD"), cancellable = true)
    private void nhqm$skipHotbar(CallbackInfoReturnable<Integer> cir) {
        Inventory self = (Inventory) (Object) this;
        if (!PlayerSettings.pickupEnabled(self.player)) {
            return;
        }
        for (int i = 9; i < self.items.size(); i++) {
            if (self.items.get(i).isEmpty()) {
                cir.setReturnValue(i);
                return;
            }
        }
        cir.setReturnValue(-1);
    }
}