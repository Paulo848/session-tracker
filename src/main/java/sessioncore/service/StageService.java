package sessioncore.service;

import java.util.Collections;
import java.util.List;
import sessioncore.model.Stage;
import sessioncore.repository.StageRepository;

public class StageService {

    private final StageRepository stageRepository;

    public StageService(StageRepository stageRepository) {
        this.stageRepository = stageRepository;
    }

    public List<Stage> getAllStages() {
        return Collections.emptyList();
    }

    public void createStage(String name, int areaId, int order) {
        // TODO: implement validation, rules and repository calls.
    }
}
