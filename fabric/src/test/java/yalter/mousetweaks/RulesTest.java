package yalter.mousetweaks;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.world.inventory.*;
import org.junit.jupiter.api.Test;
import yalter.mousetweaks.Rules.DropSlot;

class RulesTest {
    @Test
    void stationMenusKeepVanillaShiftClick() {
        for (var menu : List.of(CraftingMenu.class, InventoryMenu.class, StonecutterMenu.class, AnvilMenu.class,
                SmithingMenu.class, MerchantMenu.class))
            assertTrue(Rules.isStationMenu(menu), menu.getSimpleName());
        for (var menu : List.of(ChestMenu.class, ShulkerBoxMenu.class, HopperMenu.class))
            assertFalse(Rules.isStationMenu(menu), menu.getSimpleName());
    }

    @Test
    void inputsSentByCodeAreNotUserClicks() {
        var click = new Rules.UserClick();
        assertFalse(click.consume(0));
        assertFalse(click.consume(1));
    }

    @Test
    void userClickCountsOnceForItsOwnSlot() {
        var click = new Rules.UserClick();
        click.begin(5);
        assertFalse(click.consume(1)); // another mod acting on another slot during the click
        assertTrue(click.consume(5));
        assertFalse(click.consume(5));
        click.begin(5);
        click.end();
        assertFalse(click.consume(5));
        click.begin(-999);
        assertFalse(click.consume(-999));
    }

    @Test
    void dropAllKeepsArmorAndOffhand() {
        var worn = new DropSlot(true, true, false, 8);
        var stored = new DropSlot(true, false, false, 84);
        var all = List.of(worn, stored);
        assertTrue(Rules.keptByDropAll(worn, all));
        assertFalse(Rules.keptByDropAll(stored, all));
    }

    @Test
    void dropAllKeepsTheWholeButtonRow() {
        var storage = new DropSlot(false, false, false, 18);
        var button = new DropSlot(false, false, true, 108);
        var tool = new DropSlot(false, false, false, 108);
        var player = new DropSlot(true, false, false, 108);
        var all = List.of(storage, button, tool, player);
        assertTrue(Rules.keptByDropAll(button, all));
        assertTrue(Rules.keptByDropAll(tool, all));
        assertFalse(Rules.keptByDropAll(storage, all));
        assertFalse(Rules.keptByDropAll(player, all));
    }

    /** The screen mixin targets this overload by descriptor; a game update that changes it must fail here. */
    @Test
    void mouseClickOverloadStillExists() {
        assertDoesNotThrow(() -> AbstractContainerScreen.class.getDeclaredMethod("slotClicked", Slot.class, int.class,
                MouseButtonEvent.class, ContainerInput.class));
    }
}
