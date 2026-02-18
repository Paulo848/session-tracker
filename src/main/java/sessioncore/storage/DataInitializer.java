package sessioncore.storage;

import java.nio.charset.StandardCharsets;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

import static java.nio.charset.StandardCharsets.UTF_8;

/**
 * Initializes the filesystem-backed data storage layout.
 * <p>
 * This class is responsible only for creating required directories/files and
 * does not apply any domain or business rules.
 */
public class DataInitializer {
    private final Path dataRoot;

    public DataInitializer(Path dataRoot) {
        this.dataRoot = dataRoot;
    }

    /**
     * Ensures the data directory structure and baseline JSON files exist.
     * <p>
     * Creates missing directories and creates missing JSON files initialized with
     * exactly {@code []\n}. Existing files are left unchanged.
     */
    public void initialize() {
        Path areasDir = dataRoot.resolve("areas");
        Path tagsDir = dataRoot.resolve("tags");
        Path stagesDir = dataRoot.resolve("stages");
        Path sessionsDir = dataRoot.resolve("sessions");

        ensureDir(dataRoot);
        ensureDir(areasDir);
        ensureDir(tagsDir);
        ensureDir(stagesDir);
        ensureDir(sessionsDir);

        ensureJsonArrayFile(areasDir.resolve("areas.json"));
        ensureJsonArrayFile(tagsDir.resolve("tags.json"));
        ensureJsonArrayFile(stagesDir.resolve("stages.json"));
    }

    private void ensureDir(Path dir) {
        try {
            Files.createDirectories(dir);
        } catch (IOException e) {
            throw new RuntimeException("Failed to create directory: " + dir, e);
        }
    }

    private void ensureJsonArrayFile(Path file) {
        if (Files.exists(file)) {
            return;
        }

        try {
            Files.writeString(file, "[]\n", UTF_8, StandardOpenOption.CREATE_NEW);
        } catch (IOException e) {
            throw new RuntimeException("Failed to create JSON file: " + file, e);
        }
    }
}
