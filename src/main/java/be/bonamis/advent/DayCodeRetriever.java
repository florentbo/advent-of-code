package be.bonamis.advent;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public class DayCodeRetriever {
    public static void main(String[] args) throws IOException {
        int year = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);
        String url = "https://adventofcode.com/" + year + "/day/" + day;
        Document page = Jsoup.connect(url).get();
        saveCodes(page, Path.of("src/test/resources"), year, day);
    }

    static void saveCodes(Document page, Path resources, int year, int day) throws IOException {
        var codes = page.select("code");
        if (codes.isEmpty()) {
            throw new IOException("No code elements found for " + year + " day " + day);
        }

        String paddedDay = String.format(Locale.ROOT, "%02d", day);
        Path directory = resources.resolve(Integer.toString(year)).resolve(paddedDay);
        Map<Path, String> newFiles = new LinkedHashMap<>();
        for (int i = 0; i < codes.size(); i++) {
            String name = String.format(Locale.ROOT, "%d_%s_%02d_code.txt", year, paddedDay, i);
            Path file = directory.resolve(name);
            String content = codes.get(i).html();
            if (Files.notExists(file)) {
                newFiles.put(file, content);
            } else if (!Files.readString(file).equals(content)) {
                throw new IOException("Existing code file differs: " + file);
            }
        }

        Files.createDirectories(directory);
        for (var entry : newFiles.entrySet()) {
            Files.writeString(entry.getKey(), entry.getValue(), StandardOpenOption.CREATE_NEW);
            System.out.println(entry.getKey());
        }
    }
}
