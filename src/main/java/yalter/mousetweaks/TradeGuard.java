package yalter.mousetweaks;

import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.MerchantMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/** Stops emeralds being thrown away by accident while a trade menu is open. */
public final class TradeGuard {
    private TradeGuard() {
    }

    public static boolean isTradeMenu(AbstractContainerMenu menu) {
        return menu instanceof MerchantMenu;
    }

    /** True if this click would drop emeralds out of the trade menu (Q / Ctrl+Q over one, or letting go of one outside). */
    public static boolean blocksClick(AbstractContainerMenu menu, int slot, ContainerInput input) {
        if (Main.config == null || !Main.config.blockEmeraldDropInTrade || !isTradeMenu(menu))
            return false;
        if (input == ContainerInput.THROW)
            return slot >= 0 && slot < menu.slots.size() && menu.getSlot(slot).getItem().is(Items.EMERALD);
        if (input == ContainerInput.PICKUP && slot == -999) {
            ItemStack carried = menu.getCarried();
            return carried.is(Items.EMERALD);
        }
        return false;
    }
}
