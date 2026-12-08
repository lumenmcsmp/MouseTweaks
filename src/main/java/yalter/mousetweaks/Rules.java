package yalter.mousetweaks;

import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.AbstractCraftingMenu;
import net.minecraft.world.inventory.ItemCombinerMenu;
import net.minecraft.world.inventory.MerchantMenu;
import net.minecraft.world.inventory.StonecutterMenu;

import java.util.List;

/** Decisions about what the fork's tweaks may touch, kept free of game state so they can be unit tested. */
public final class Rules {
    private Rules() {
    }

    /** custom_data key LumenBackpacks puts on the button/filler items of its windows. */
    public static final String BACKPACK_UI_KEY = "lumenbackpacks_ui";

    /**
     * Menus whose non-inventory slots are ingredients or results (crafting table and 2x2 grid, anvil, smithing,
     * stonecutter, villager). Shift-clicks there are always left to vanilla.
     */
    public static boolean isStationMenu(Class<? extends AbstractContainerMenu> menu) {
        return AbstractCraftingMenu.class.isAssignableFrom(menu) || ItemCombinerMenu.class.isAssignableFrom(menu)
                || StonecutterMenu.class.isAssignableFrom(menu) || MerchantMenu.class.isAssignableFrom(menu);
    }

    /**
     * One slot as drop-all sees it: {@code equipped} is worn armor or the offhand, {@code button} holds a window button
     * item, {@code y} identifies the row.
     */
    public record DropSlot(boolean playerSide, boolean equipped, boolean button, int y) {
    }

    /**
     * Whether drop-all must leave this slot alone: equipment, window buttons, and every slot sharing a container row
     * with a button (the backpack's tool/power row).
     */
    public static boolean keptByDropAll(DropSlot slot, List<DropSlot> all) {
        if (slot.equipped() || slot.button())
            return true;
        return !slot.playerSide() && all.stream().anyMatch(o -> !o.playerSide() && o.button() && o.y() == slot.y());
    }

    /**
     * Remembers which slot the user is clicking right now with the mouse, so that container inputs sent by code (other
     * mods call the game mode directly) are never mistaken for a user's shift-click.
     */
    public static final class UserClick {
        private int slot = -1;

        public void begin(int slotIndex) {
            slot = slotIndex;
        }

        public void end() {
            slot = -1;
        }

        /** True once, for the input that matches the click in progress. */
        public boolean consume(int slotIndex) {
            if (slotIndex < 0 || slotIndex != slot)
                return false;
            slot = -1;
            return true;
        }
    }
}
