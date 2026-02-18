package sessioncore.model;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.regex.Pattern;

public class Session {

    private static final ZoneId DEFAULT_ZONE = ZoneId.of("America/Bogota");
    private static final Pattern SESSION_ID_PATTERN = Pattern.compile("[0-9A-Fa-f]{4}");

    private final String id;
    private final String tagId;
    private final String stageFromId;
    private final ZonedDateTime startTime;

    private String stageToId;      // null until complete
    private ZonedDateTime endTime; // null until complete
    private String notes;          // null allowed
    private boolean completed;

    // --- constructors ---

    /** In-progress session */
    public Session(String id, String tagId, String stageFromId) {
        this.id = requireValidId(id);
        this.tagId = Tag.requireValidId(tagId);
        this.stageFromId = Stage.requireValidId(stageFromId);
        this.startTime = ZonedDateTime.now(DEFAULT_ZONE);

        this.completed = false;
        this.stageToId = null;
        this.endTime = null;
        this.notes = null;
    }

    /** Completed session (loaded from storage) */
    public Session(
            String id,
            String tagId,
            String stageFromId,
            String stageToId,
            ZonedDateTime startTime,
            ZonedDateTime endTime,
            String notes
    ) {
        this.id = requireValidId(id);
        this.tagId = Tag.requireValidId(tagId);
        this.stageFromId = Stage.requireValidId(stageFromId);

        if (startTime == null) throw new IllegalArgumentException("startTime must not be null");
        if (endTime == null) throw new IllegalArgumentException("endTime must not be null");
        if (endTime.isBefore(startTime)) throw new IllegalArgumentException("endTime must not be before startTime");

        this.startTime = startTime;

        // stageToId required for completed session
        if (stageToId == null || stageToId.isBlank()) {
            throw new IllegalArgumentException("stageToId must not be null or blank");
        }
        this.stageToId = Stage.requireValidId(stageToId);

        this.endTime = endTime;
        this.notes = (notes == null ? null : notes.trim());
        this.completed = true;
    }

    // --- lifecycle ---

    /**
     * Completes the session. This is the ONLY way to set endTime/stageToId/completed.
     *
     * @param stageToId required, must be valid
     * @param endTime required, must be >= startTime
     * @param notes optional
     * @return true if completed now; false if it was already completed
     */
    public boolean complete(String stageToId, ZonedDateTime endTime, String notes) {
        if (completed) return false;

        if (stageToId == null || stageToId.isBlank()) {
            throw new IllegalArgumentException("stageToId must not be null or blank");
        }
        if (endTime == null) throw new IllegalArgumentException("endTime must not be null");

        if (endTime.isBefore(startTime)) {
            throw new IllegalArgumentException("endTime must not be before startTime");
        }

        this.stageToId = Stage.requireValidId(stageToId);
        this.endTime = endTime;
        this.notes = (notes == null ? null : notes.trim());
        this.completed = true;
        return true;
    }

    /** Convenience: completes without changing stage (stageToId = stageFromId) */
    public boolean complete() {
        return complete(this.stageFromId, ZonedDateTime.now(DEFAULT_ZONE), null);
    }

    // --- getters only (no setters) ---

    public String getId() { return id; }
    public String getTagId() { return tagId; }
    public String getStageFromId() { return stageFromId; }
    public ZonedDateTime getStartTime() { return startTime; }

    public String getStageToId() { return stageToId; }
    public ZonedDateTime getEndTime() { return endTime; }
    public String getNotes() { return notes; }
    public boolean isCompleted() { return completed; }

    // --- id validation ---

    public static boolean isValidId(String id) {
        return id != null && SESSION_ID_PATTERN.matcher(id).matches();
    }

    @Contract("null -> fail")
    public static @NotNull String requireValidId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id must not be null or blank");
        }
        if (!isValidId(id)) {
            throw new IllegalArgumentException("id must be exactly 4 hex digits");
        }
        return id;
    }
}
