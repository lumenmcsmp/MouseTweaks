package yalter.mousetweaks.mixin;

import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yalter.mousetweaks.TradeGuard;

@Mixin(MultiPlayerGameMode.class)
public class MultiPlayerGameModeMixin {
    @Inject(method = "handleContainerInput", at = @At("HEAD"), cancellable = true)
    private void mousetweaks$noEmeraldDrop(int containerId, int slot, int button, ContainerInput input, Player player, CallbackInfo ci) {
        if (player.containerMenu.containerId == containerId && TradeGuard.blocksClick(player.containerMenu, slot, input))
            ci.cancel();
    }
}
