package yalter.mousetweaks;

import com.google.gson.JsonParser;
import org.junit.jupiter.api.Test;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class LangTest {
    private static Set<String> keys(String file) throws Exception {
        try (var in = LangTest.class.getResourceAsStream("/assets/mousetweaks/lang/" + file + ".json")) {
            return JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonObject().keySet();
        }
    }

    @Test
    void spanishHasTheSameKeys() throws Exception {
        assertEquals(keys("en_us"), keys("es_ar"));
    }
}
