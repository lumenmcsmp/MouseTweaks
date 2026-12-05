package yalter.mousetweaks;

import java.io.*;
import java.util.Properties;

public class Config {
    private static final Properties defaultValues = new Properties();
    private String fileName;

    public boolean rmbTweak = true;
    public boolean lmbTweakWithItem = true;
    public boolean lmbTweakWithoutItem = true;
    public boolean wheelTweak = true;
    public WheelSearchOrder wheelSearchOrder = WheelSearchOrder.LAST_TO_FIRST;
    public WheelScrollDirection wheelScrollDirection = WheelScrollDirection.NORMAL;
    public ScrollItemScaling scrollItemScaling = ScrollItemScaling.PROPORTIONAL;
    public boolean ignoreHotbarOnDragMove = true;
    public boolean ignoreHotbarOnShiftClick = true;
    public boolean blockEmeraldDropInTrade = true;
    public static boolean debug = false;

    Config(String fileName) {
        this.fileName = fileName;
    }

    public void read() {
        Properties properties = new Properties(defaultValues);

        try {
            FileReader configReader = new FileReader(fileName);
            properties.load(configReader);
            configReader.close();
        } catch (FileNotFoundException ignored) {
            // If the config does not exist, generate the default one.
            Logger.Log("Generating the config file at: " + fileName);
            save();
            return;
        } catch (IOException e) {
            Logger.Log("Failed to read the config file: " + fileName);
            e.printStackTrace();
        }

        rmbTweak = parseIntOrDefault(properties.getProperty(Constants.CONFIG_RMB_TWEAK), 1) != 0;
        lmbTweakWithItem = parseIntOrDefault(properties.getProperty(Constants.CONFIG_LMB_TWEAK_WITH_ITEM), 1) != 0;
        lmbTweakWithoutItem = parseIntOrDefault(properties.getProperty(Constants.CONFIG_LMB_TWEAK_WITHOUT_ITEM), 1)
                != 0;
        wheelTweak = parseIntOrDefault(properties.getProperty(Constants.CONFIG_WHEEL_TWEAK), 1) != 0;
        wheelSearchOrder
                = WheelSearchOrder.fromId(parseIntOrDefault(properties.getProperty(Constants.CONFIG_WHEEL_SEARCH_ORDER),
                1));
        wheelScrollDirection
                =
                WheelScrollDirection.fromId(parseIntOrDefault(properties.getProperty(Constants.CONFIG_WHEEL_SCROLL_DIRECTION),
                        0));
        scrollItemScaling = ScrollItemScaling.fromId(parseIntOrDefault(properties.getProperty(Constants.CONFIG_SCROLL_ITEM_SCALING), 0));
        ignoreHotbarOnDragMove = parseIntOrDefault(properties.getProperty(Constants.CONFIG_IGNORE_HOTBAR_DRAG), 1) != 0;
        ignoreHotbarOnShiftClick = parseIntOrDefault(properties.getProperty(Constants.CONFIG_IGNORE_HOTBAR_CLICK), 1) != 0;
        blockEmeraldDropInTrade = parseIntOrDefault(properties.getProperty(Constants.CONFIG_BLOCK_EMERALD_DROP), 1) != 0;
        debug = parseIntOrDefault(properties.getProperty(Constants.CONFIG_DEBUG), 0) != 0;
    }

    private static int parseIntOrDefault(String s, int defaultValue) {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    public void save() {
        try {
            File config = new File(fileName);
            boolean existed = config.exists();
            File parentDir = config.getParentFile();
            if (!parentDir.exists())
                parentDir.mkdirs();

            FileWriter configWriter = new FileWriter(config);

            writeBoolean(configWriter, Constants.CONFIG_RMB_TWEAK, rmbTweak);
            writeBoolean(configWriter, Constants.CONFIG_LMB_TWEAK_WITH_ITEM, lmbTweakWithItem);
            writeBoolean(configWriter, Constants.CONFIG_LMB_TWEAK_WITHOUT_ITEM, lmbTweakWithoutItem);
            writeBoolean(configWriter, Constants.CONFIG_WHEEL_TWEAK, wheelTweak);
            writeString(configWriter, Constants.CONFIG_WHEEL_SEARCH_ORDER, String.valueOf(wheelSearchOrder.ordinal()));
            writeString(configWriter,
                    Constants.CONFIG_WHEEL_SCROLL_DIRECTION,
                    String.valueOf(wheelScrollDirection.ordinal()));
            writeString(configWriter, Constants.CONFIG_SCROLL_ITEM_SCALING, String.valueOf(scrollItemScaling.ordinal()));
            writeBoolean(configWriter, Constants.CONFIG_IGNORE_HOTBAR_DRAG, ignoreHotbarOnDragMove);
            writeBoolean(configWriter, Constants.CONFIG_IGNORE_HOTBAR_CLICK, ignoreHotbarOnShiftClick);
            writeBoolean(configWriter, Constants.CONFIG_BLOCK_EMERALD_DROP, blockEmeraldDropInTrade);
            writeBoolean(configWriter, Constants.CONFIG_DEBUG, debug);

            configWriter.close();

            if (!existed)
                Logger.Log("Created the config file.");
        } catch (IOException e) {
            Logger.Log("Failed to write the config file: " + fileName);
            e.printStackTrace();
        }
    }

    private static void writeString(FileWriter configWriter, String name, String value) throws IOException {
        configWriter.write(name + '=' + value + '\n');
    }

    private static void writeBoolean(FileWriter configWriter, String name, boolean value) throws IOException {
        writeString(configWriter, name, value ? "1" : "0");
    }

    static {
        defaultValues.setProperty(Constants.CONFIG_RMB_TWEAK, "1");
        defaultValues.setProperty(Constants.CONFIG_LMB_TWEAK_WITH_ITEM, "1");
        defaultValues.setProperty(Constants.CONFIG_LMB_TWEAK_WITHOUT_ITEM, "1");
        defaultValues.setProperty(Constants.CONFIG_WHEEL_TWEAK, "1");
        defaultValues.setProperty(Constants.CONFIG_WHEEL_SEARCH_ORDER, "1");
        defaultValues.setProperty(Constants.CONFIG_WHEEL_SCROLL_DIRECTION, "0");
        defaultValues.setProperty(Constants.CONFIG_SCROLL_ITEM_SCALING, "0");
        defaultValues.setProperty(Constants.CONFIG_IGNORE_HOTBAR_DRAG, "1");
        defaultValues.setProperty(Constants.CONFIG_IGNORE_HOTBAR_CLICK, "1");
        defaultValues.setProperty(Constants.CONFIG_BLOCK_EMERALD_DROP, "1");
        defaultValues.setProperty(Constants.CONFIG_DEBUG, "0");
    }
}
