package yalter.mousetweaks.mixin;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yalter.mousetweaks.Main;

/**
 * Marks real mouse clicks: only the screen's own mouse handlers go through the {@code slotClicked} overload that takes
 * the mouse event.
 */
@Mixin(AbstractContainerScreen.class)
public class AbstractContainerScreenMixin {
    private static final String MOUSE_SLOT_CLICKED = "slotClicked(Lnet/minecraft/world/inventory/Slot;ILnet/minecraft/client/input/MouseButtonEvent;Lnet/minecraft/world/inventory/ContainerInput;)V";

    @Inject(method = MOUSE_SLOT_CLICKED, at = @At("HEAD"))
    private void mousetweaks$userClickBegins(Slot slot, int index, MouseButtonEvent event, ContainerInput input, CallbackInfo ci) {
        Main.userClick.begin(slot != null ? slot.index : index);
    }

    @Inject(method = MOUSE_SLOT_CLICKED, at = @At("RETURN"))
    private void mousetweaks$userClickEnds(Slot slot, int index, MouseButtonEvent event, ContainerInput input, CallbackInfo ci) {
        Main.userClick.end();
    }
}
