package be.bonamis.advent;

import org.jsoup.Jsoup;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;

import static org.junit.jupiter.api.Assertions.*;

class DayCodeRetrieverTest {
    @TempDir
    Path resources;

    @Test
    void savesInlineAndMultilineCodeInPageOrderAndSkipsExistingFiles() throws IOException {
        var page = Jsoup.parse("<p>Try <code>red</code>.</p><pre><code>one\n  <em>two</em>\n</code></pre>");

        DayCodeRetriever.saveCodes(page, resources, 2026, 3);

        Path inline = resources.resolve("2026/03/2026_03_00_code.txt");
        Path block = resources.resolve("2026/03/2026_03_01_code.txt");
        assertEquals("red", Files.readString(inline));
        assertEquals("one\n  <em>two</em>", Files.readString(block));

        Files.setLastModifiedTime(inline, FileTime.fromMillis(1_000));
        var modified = Files.getLastModifiedTime(inline);
        DayCodeRetriever.saveCodes(page, resources, 2026, 3);
        assertEquals(modified, Files.getLastModifiedTime(inline));
    }

    @Test
    void reportsConflictBeforeWritingAnyNewFiles() throws IOException {
        Path existing = resources.resolve("2026/03/2026_03_01_code.txt");
        Files.createDirectories(existing.getParent());
        Files.writeString(existing, "edited fixture");
        var page = Jsoup.parse("<code>red</code><code>blue</code>");

        var error = assertThrows(IOException.class,
                () -> DayCodeRetriever.saveCodes(page, resources, 2026, 3));

        assertTrue(error.getMessage().contains(existing.toString()));
        assertEquals("edited fixture", Files.readString(existing));
        assertFalse(Files.exists(existing.resolveSibling("2026_03_00_code.txt")));
    }

    @Test
    void pageWithoutCodeLeavesNoOutput() {
        var page = Jsoup.parse("<p>No code here</p>");

        assertThrows(IOException.class, () -> DayCodeRetriever.saveCodes(page, resources, 2026, 3));
        assertFalse(Files.exists(resources.resolve("2026")));
    }
}
