package com.example.nohotbarquickmove.mixin;

import com.example.nohotbarquickmove.QuickMoveState;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Slot.class)
public abstract class SlotMixin {

    @Inject(method = "mayPlace", at = @At("HEAD"), cancellable = true)
    private void nhqm$noHotbar(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (!QuickMoveState.CLICK.get()) {
            return;
        }
        Slot self = (Slot) (Object) this;
        if (self.container instanceof Inventory && self.getContainerSlot() < 9) {
            cir.setReturnValue(false);
        }
    }
}