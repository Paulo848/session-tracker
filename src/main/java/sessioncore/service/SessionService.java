package sessioncore.service;

import java.util.Collections;
import java.util.List;
import sessioncore.model.Session;
import sessioncore.model.Stage;
import sessioncore.repository.AreaRepository;
import sessioncore.repository.SessionRepository;
import sessioncore.repository.StageRepository;
import sessioncore.repository.TagRepository;

public class SessionService {

    private final SessionRepository sessionRepository;
    private final TagRepository tagRepository;
    private final StageRepository stageRepository;
    private final AreaRepository areaRepository;

    public SessionService(
            SessionRepository sessionRepository,
            TagRepository tagRepository,
            StageRepository stageRepository,
            AreaRepository areaRepository
    ) {
        this.sessionRepository = sessionRepository;
        this.tagRepository = tagRepository;
        this.stageRepository = stageRepository;
        this.areaRepository = areaRepository;
    }

    public List<Session> getSessionsOfWeek(int week) {
        return Collections.emptyList();
    }

    public List<Session> getSessionsByTag(int tagId) {
        return Collections.emptyList();
    }

    public List<Session> getSessionsByArea(int areaId) {
        return Collections.emptyList();
    }

    public void createSession(int tagId, Stage stageFrom) {
        // TODO: implement validation, rules and repository calls.
    }

    public void completeSession(int sessionId, Stage stageTo, String notes) {
        // TODO: implement validation, rules and repository calls.
    }
}
