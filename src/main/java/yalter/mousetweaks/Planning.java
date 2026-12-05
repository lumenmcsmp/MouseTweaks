package yalter.mousetweaks;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiPredicate;

/** Pure slot-picking logic (no Minecraft types), so it can be unit tested. */
public final class Planning {
    private Planning() {
    }

    /** One slot's contents: {@code stack} is null when empty; {@code max} is how many items the slot holds for it. */
    public record Cell<T>(T stack, int count, int max) {
        public boolean isEmpty() {
            return stack == null || count <= 0;
        }
    }

    /**
     * Which target cells to left-click, in order, to place {@code count} items of {@code moving}: partial stacks of the
     * same item first, then empty cells. Stops once everything fits; if the targets cannot hold it all the plan simply
     * covers what fits (the caller puts the rest back).
     */
    public static <T> List<Integer> fillPlan(T moving, int count, List<Cell<T>> targets, BiPredicate<T, T> same) {
        List<Integer> plan = new ArrayList<>();
        int left = count;
        for (int i = 0; i < targets.size() && left > 0; i++) {
            Cell<T> c = targets.get(i);
            if (c.isEmpty() || !same.test(c.stack(), moving)) continue;
            int room = c.max() - c.count();
            if (room <= 0) continue;
            plan.add(i);
            left -= room;
        }
        for (int i = 0; i < targets.size() && left > 0; i++) {
            Cell<T> c = targets.get(i);
            if (!c.isEmpty() || c.max() <= 0) continue;
            plan.add(i);
            left -= c.max();
        }
        return plan;
    }

    /** Indexes of every non-empty cell holding the same item as cell {@code hovered}, hovered one included. */
    public static <T> List<Integer> sameKind(List<Cell<T>> cells, int hovered, BiPredicate<T, T> same) {
        List<Integer> out = new ArrayList<>();
        if (hovered < 0 || hovered >= cells.size() || cells.get(hovered).isEmpty()) return out;
        T ref = cells.get(hovered).stack();
        for (int i = 0; i < cells.size(); i++) {
            Cell<T> c = cells.get(i);
            if (!c.isEmpty() && same.test(c.stack(), ref)) out.add(i);
        }
        return out;
    }
}
