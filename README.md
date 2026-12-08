# Mouse Tweaks

A mod that enhances inventory management by adding various functions to the mouse buttons.

## How to build

- `./gradlew -p fabric build`
- `./gradlew -p neoforge build`
- `./gradlew -p forge build`

## Running client gametests

These tests start Minecraft, then fully autonomously emulate input to test Mouse Tweaks functions.

```
./gradlew -p fabric runClientGametest
```

You can run them in a headless mode (no window) with `xvfb-run`:

```
xvfb-run ./gradlew -p fabric runClientGametest
```

## Compatibility

Mouse Tweaks should work with everything based on `AbstractContainerScreen`. If your GUI isn't based
on `AbstractContainerScreen`, or if you want to provide additional compatibility, take a look
at `src/main/java/yalter/mousetweaks/api/`.

## Fork additions (LumenMC, 2.32.2)

- **Shift-drag from a container skips the hotbar**: items go to the inventory rows only (toggle in the options screen).
- **Shift-click from a container skips the hotbar** too: items go to the inventory rows only, nothing is lost if they do not fit (toggle in the options screen). Only your own mouse clicks are affected (shift-clicks sent by other mods are left alone), and the ingredient/result slots of crafting, stonecutter, anvil, smithing and villager screens keep the vanilla shift-click.
- **Ctrl+Shift+Q** over an item drops every stack of the same item on that side (your inventory, or the container). Worn armor, the offhand and the button row of LumenBackpacks windows are never dropped.
- **No dropping emeralds in the trade menu** (toggle in the options screen).

Fork of [YaLTeR/MouseTweaks](https://github.com/YaLTeR/MouseTweaks) (BSD-3-Clause). Fabric 26.3 build only.
