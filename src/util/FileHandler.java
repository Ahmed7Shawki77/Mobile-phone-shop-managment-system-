package util;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class FileHandler {
    public static List<String> readLines(String filePath) throws IOException {
        Path path = Paths.get(filePath);
        return Files.readAllLines(path, StandardCharsets.UTF_8);
    }

    public static void writeLines(String filePath, List<String> lines)
            throws IOException {
        Path path = Paths.get(filePath);
        Files.write(path, lines, StandardCharsets.UTF_8);
    }

    public static void appendLine(String filePath, String line)
            throws IOException {
        Path path = Paths.get(filePath);
        Files.write(path, List.of(line), StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }
}
