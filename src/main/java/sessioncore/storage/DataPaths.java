package sessioncore.storage;

import sessioncore.time.IsoWeek;

import java.nio.file.Path;
import java.util.regex.Pattern;

/**
 * Centralizes filesystem paths for the data storage layout.
 * <p>
 * This class only builds {@link Path} instances and performs light input
 * validation for session-week file names.
 */
public class DataPaths {
    private static final Pattern ISO_WEEK_PATTERN = Pattern.compile("\\d{4}-W(0[1-9]|[1-4][0-9]|5[0-3])\n");

    private final Path dataRoot;

    public DataPaths(Path dataRoot) {
        this.dataRoot = dataRoot;
    }

    public Path dataRoot() {
        return dataRoot;
    }

    public Path areasDir() {
        return dataRoot.resolve("areas");
    }

    public Path tagsDir() {
        return dataRoot.resolve("tags");
    }

    public Path stagesDir() {
        return dataRoot.resolve("stages");
    }

    public Path sessionsDir() {
        return dataRoot.resolve("sessions");
    }

    public Path areasFile() {
        return areasDir().resolve("areas.json");
    }

    public Path tagsFile() {
        return tagsDir().resolve("tags.json");
    }

    public Path stagesFile() {
        return stagesDir().resolve("stages.json");
    }

    public Path sessionsFile(IsoWeek isoWeek_) {
        String isoWeek = isoWeek_.toString();
        if (isoWeek == null || !ISO_WEEK_PATTERN.matcher(isoWeek).matches()) {
            throw new IllegalArgumentException(
                    "Invalid isoWeek format: '" + isoWeek + "'. Expected format: YYYY-Www (e.g., 2026-W07)."
            );
        }
        return sessionsDir().resolve(isoWeek + ".json");
    }
}
