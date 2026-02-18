package sessioncore.model;

import java.util.regex.Pattern;

/**
 * Represents a tag associated with an area and a current stage.
 */
public class Tag {

    private static final Pattern TAG_ID_PATTERN = Pattern.compile("\\d{4}");
    private static final int NAME_MAX_LENGTH = 80;

    private String id;
    private String name;
    private String areaId;
    private String currentStageId;

    public Tag(String id, String name, String areaId, String currentStageId) {
        setId(id);
        setName(name);
        setAreaId(areaId);
        setCurrentStageId(currentStageId);
    }

    public String getId() { return id; }

    public void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id must not be null or blank");
        }
        if (!TAG_ID_PATTERN.matcher(id).matches()) {
            throw new IllegalArgumentException("id must be exactly 4 digits");
        }
        this.id = id;
    }

    public String getName() { return name; }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be null or blank");
        }

        String trimmed = name.trim();

        if (trimmed.length() > NAME_MAX_LENGTH) {
            throw new IllegalArgumentException("name must be at most " + NAME_MAX_LENGTH + " characters");
        }

        // Avoid weird invisible/control characters in names
        if (trimmed.chars().anyMatch(Character::isISOControl)) {
            throw new IllegalArgumentException("name must not contain control characters");
        }

        this.name = trimmed;
    }

    public String getAreaId() { return areaId; }

    public void setAreaId(String areaId) {
        this.areaId = Area.requireValidId(areaId);
    }

    public String getCurrentStageId() { return currentStageId; }

    public void setCurrentStageId(String currentStageId) {
        this.currentStageId = Stage.requireValidId(currentStageId);
    }

    public static boolean isValidId(String id) {
        return id != null && TAG_ID_PATTERN.matcher(id).matches();
    }

    public static String requireValidId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("tagId must not be null or blank");
        }
        if (!isValidId(id)) {
            throw new IllegalArgumentException("tagId must be exactly 4 digits");
        }
        return id;
    }
}
