package yalter.mousetweaks;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;
import yalter.mousetweaks.Planning.Cell;

class PlanningTest {
    private static Cell<String> cell(String item, int count) {
        return new Cell<>(item, count, 64);
    }

    private static Cell<String> empty() {
        return new Cell<>(null, 0, 64);
    }

    @Test
    void partialStacksBeforeEmptySlots() {
        var cells = List.of(empty(), cell("stone", 60), empty(), cell("stone", 10));
        assertEquals(List.of(1, 3), Planning.fillPlan("stone", 20, cells, String::equals));
    }

    @Test
    void emptySlotsOnlyWhenPartialsAreNotEnough() {
        var cells = List.of(empty(), cell("stone", 60), empty());
        assertEquals(List.of(1, 0), Planning.fillPlan("stone", 20, cells, String::equals));
    }

    @Test
    void stopsOnceEverythingFits() {
        var cells = List.of(cell("stone", 60), cell("stone", 10), empty());
        assertEquals(List.of(0, 1), Planning.fillPlan("stone", 20, cells, String::equals));
    }

    @Test
    void neverPicksOtherItemsOrFullStacks() {
        var cells = List.of(cell("dirt", 5), cell("stone", 64), empty());
        assertEquals(List.of(2), Planning.fillPlan("stone", 5, cells, String::equals));
    }

    @Test
    void emptyPlanWhenNoRoom() {
        var cells = List.of(cell("dirt", 5), cell("stone", 64));
        assertTrue(Planning.fillPlan("stone", 5, cells, String::equals).isEmpty());
    }

    @Test
    void coversOnlyWhatFits() {
        var cells = List.of(empty());
        assertEquals(List.of(0), Planning.fillPlan("stone", 200, cells, String::equals));
    }

    @Test
    void sameKindFindsEveryMatchOnly() {
        var cells = List.of(cell("stone", 3), cell("dirt", 4), empty(), cell("stone", 64));
        assertEquals(List.of(0, 3), Planning.sameKind(cells, 3, String::equals));
    }

    @Test
    void sameKindOfEmptyOrOutOfRangeIsNothing() {
        var cells = List.of(cell("stone", 3), empty());
        assertTrue(Planning.sameKind(cells, 1, String::equals).isEmpty());
        assertTrue(Planning.sameKind(cells, 7, String::equals).isEmpty());
    }
}
