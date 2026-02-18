package sessioncore.model;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.regex.Pattern;

/**
 * Represents a workflow stage.
 */
public class Stage {

    private static final Pattern STAGE_ID_PATTERN = Pattern.compile("\\d{4}");

    private String id;
    private String name;
    private int wip;

    /**
     * Creates a stage.
     *
     * @param id unique identifier
     * @param name display name
     * @param wip work-in-progress limit
     * @throws IllegalArgumentException if id or name is null/blank, or if wip is negative
     */
    public Stage(String id, String name, int wip) {
        setId(id);
        setName(name);
        setWip(wip);
    }

    /** Returns the stage identifier. */
    public String getId() { return id; }

    /** Sets the stage identifier. */
    public void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id must not be null or blank");
        }
        if (!STAGE_ID_PATTERN.matcher(id).matches()) {
            throw new IllegalArgumentException("id must be exactly 4 digits");
        }
        this.id = id;
    }

    /** Returns the stage name. */
    public String getName() { return name; }

    /** Sets the stage name. */
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be null or blank");
        }
        this.name = name;
    }

    /** Returns the WIP limit. */
    public int getWip() { return wip; }

    /** Sets the WIP limit. */
    public void setWip(int wip) {
        if (wip < 0) {
            throw new IllegalArgumentException("wip must be non-negative");
        }
        this.wip = wip;
    }

    /**
     * Creates a Stage from a Map (typically parsed from JSON).
     */
    @Contract("null -> fail")
    public static @NotNull Stage fromMap(Map<String, String> map) {
        if (map == null) {
            throw new IllegalArgumentException("map must not be null");
        }

        String id = map.get("id");
        String name = map.get("name");
        String wipStr = map.get("wip");

        int wip;
        try {
            wip = Integer.parseInt(wipStr);
        } catch (Exception e) {
            throw new IllegalArgumentException("wip must be a valid non-negative integer");
        }

        return new Stage(id, name, wip);
    }

    public static boolean isValidId(String id) {
        return id != null && STAGE_ID_PATTERN.matcher(id).matches();
    }

    public static String requireValidId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("stageId must not be null or blank");
        }
        if (!isValidId(id)) {
            throw new IllegalArgumentException("stageId must be exactly 4 digits");
        }
        return id;
    }


}
