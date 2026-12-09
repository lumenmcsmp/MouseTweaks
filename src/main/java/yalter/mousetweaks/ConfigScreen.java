package yalter.mousetweaks;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

public class ConfigScreen extends Screen {
    private final Screen previous;

    public ConfigScreen(Screen previous) {
        super(Component.translatable("mousetweaks.options.title"));
        this.previous = previous;
    }

    @Override
    protected void init() {
        Main.config.read();

        this.addRenderableWidget(new StringWidget(this.width / 2 - this.font.width(this.title) / 2, 15, this.width, 9, this.title, this.font));

        this.addRenderableWidget(CycleButton.onOffBuilder(Main.config.rmbTweak)
                .create(this.width / 2 - 155, this.height / 6, 150, 20,
                        Component.translatable("mousetweaks.options.rmb"), (button, value) -> Main.config.rmbTweak = value));

        this.addRenderableWidget(CycleButton.onOffBuilder(Main.config.wheelTweak)
                .create(this.width / 2 - 155, this.height / 6 + 24, 150, 20,
                        Component.translatable("mousetweaks.options.wheel"), (button, value) -> Main.config.wheelTweak = value));

        this.addRenderableWidget(CycleButton.onOffBuilder(Main.config.lmbTweakWithItem)
                .create(this.width / 2 + 5, this.height / 6, 150, 20,
                        Component.translatable("mousetweaks.options.lmb_with"), (button, value) -> Main.config.lmbTweakWithItem = value));

        this.addRenderableWidget(CycleButton.onOffBuilder(Main.config.lmbTweakWithoutItem)
                .create(this.width / 2 + 5, this.height / 6 + 24, 150, 20,
                        Component.translatable("mousetweaks.options.lmb_without"), (button, value) -> Main.config.lmbTweakWithoutItem = value));

        this.addRenderableWidget(
                CycleButton.builder((WheelSearchOrder value) -> Component.translatable(switch (value) {
                            case FIRST_TO_LAST -> "mousetweaks.options.search_order.first_to_last";
                            case LAST_TO_FIRST -> "mousetweaks.options.search_order.last_to_first";
                        }), Main.config.wheelSearchOrder)
                        .withValues(WheelSearchOrder.FIRST_TO_LAST, WheelSearchOrder.LAST_TO_FIRST)
                        .create(this.width / 2 - 155, this.height / 6 + 24 * 2, 310, 20,
                                Component.translatable("mousetweaks.options.search_order"), (button, value) -> Main.config.wheelSearchOrder = value));

        this.addRenderableWidget(
                CycleButton.builder((WheelScrollDirection value) -> Component.translatable(switch (value) {
                            case NORMAL -> "mousetweaks.options.direction.normal";
                            case INVERTED -> "mousetweaks.options.direction.inverted";
                            case INVENTORY_POSITION_AWARE -> "mousetweaks.options.direction.position_aware";
                            case INVENTORY_POSITION_AWARE_INVERTED -> "mousetweaks.options.direction.position_aware_inverted";
                        }), Main.config.wheelScrollDirection)
                        .withValues(WheelScrollDirection.NORMAL, WheelScrollDirection.INVERTED, WheelScrollDirection.INVENTORY_POSITION_AWARE, WheelScrollDirection.INVENTORY_POSITION_AWARE_INVERTED)
                        .create(this.width / 2 - 155, this.height / 6 + 24 * 3, 310, 20,
                                Component.translatable("mousetweaks.options.direction"), (button, value) -> Main.config.wheelScrollDirection = value));

        this.addRenderableWidget(
                CycleButton.builder((ScrollItemScaling value) -> Component.translatable(switch (value) {
                            case PROPORTIONAL -> "mousetweaks.options.scaling.proportional";
                            case ALWAYS_ONE -> "mousetweaks.options.scaling.always_one";
                        }), Main.config.scrollItemScaling)
                        .withValues(ScrollItemScaling.PROPORTIONAL, ScrollItemScaling.ALWAYS_ONE)
                        .create(this.width / 2 - 155, this.height / 6 + 24 * 4, 310, 20,
                                Component.translatable("mousetweaks.options.scaling"), (button, value) -> Main.config.scrollItemScaling = value));

        this.addRenderableWidget(CycleButton.onOffBuilder(Main.config.ignoreHotbarOnDragMove)
                .create(this.width / 2 - 155, this.height / 6 + 24 * 5, 150, 20,
                        Component.translatable("mousetweaks.options.shift_drag"), (button, value) -> Main.config.ignoreHotbarOnDragMove = value));

        this.addRenderableWidget(CycleButton.onOffBuilder(Main.config.ignoreHotbarOnShiftClick)
                .create(this.width / 2 + 5, this.height / 6 + 24 * 5, 150, 20,
                        Component.translatable("mousetweaks.options.shift_click"), (button, value) -> Main.config.ignoreHotbarOnShiftClick = value));

        this.addRenderableWidget(CycleButton.onOffBuilder(Main.config.blockEmeraldDropInTrade)
                .create(this.width / 2 - 155, this.height / 6 + 24 * 6, 310, 20,
                        Component.translatable("mousetweaks.options.emeralds"), (button, value) -> Main.config.blockEmeraldDropInTrade = value));

        this.addRenderableWidget(CycleButton.onOffBuilder(Config.debug)
                .create(this.width / 2 - 155, this.height / 6 + 24 * 7, 310, 20,
                        Component.translatable("mousetweaks.options.debug"), (button, value) -> Config.debug = value));

        this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> this.onClose())
                .bounds(this.width / 2 - 100, this.height - 27, 200, 20).build());
    }

    @Override
    public void onClose() {
        this.minecraft.gui.setScreen(previous);
    }

    @Override
    public void removed() {
        Main.config.save();
    }
}
