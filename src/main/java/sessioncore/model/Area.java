package sessioncore.model;

import java.util.Map;
import java.util.regex.Pattern;

/**
 * Represents an area used to organize tags.
 */
public class Area {

    private static final Pattern AREA_ID_PATTERN = Pattern.compile("\\d{4}");

    private String id;
    private String name;

    /**
     * Creates an area.
     *
     * @param id unique identifier
     * @param name display name
     * @throws IllegalArgumentException if id or name is null/blank
     */
    public Area(String id, String name) {
        setId(id);
        setName(name);
    }

    /**
     * Returns the area identifier.
     *
     * @return area id
     */
    public String getId() { return id; }

    /**
     * Sets the area identifier.
     *
     * @param id area id
     * @throws IllegalArgumentException if id is null/blank
     */
    public void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id must not be null or blank");
        }
        if (!AREA_ID_PATTERN.matcher(id).matches()) {
            throw new IllegalArgumentException("id must be exactly 4 digits");
        }
        this.id = id;
    }

    /**
     * Returns the area name.
     *
     * @return area name
     */
    public String getName() { return name; }

    /**
     * Sets the area name.
     *
     * @param name area name
     * @throws IllegalArgumentException if name is null/blank
     */
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be null or blank");
        }
        this.name = name;
    }

    @org.jetbrains.annotations.NotNull
    @org.jetbrains.annotations.Contract(value = "null -> fail; !null -> new")
    public static Area fromMap(Map<String, String> map) {
        if (map == null) throw new IllegalArgumentException("map must not be null");
        return new Area(map.get("id"), map.get("name"));
    }

    public static boolean isValidId(String id) {
        return id != null && AREA_ID_PATTERN.matcher(id).matches();
    }

    public static String requireValidId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("areaId must not be null or blank");
        }
        if (!isValidId(id)) {
            throw new IllegalArgumentException("areaId must be exactly 4 digits");
        }
        return id;
    }


}
