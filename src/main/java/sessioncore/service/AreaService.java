package sessioncore.service;

import java.util.Collections;
import java.util.List;
import sessioncore.model.Area;
import sessioncore.repository.AreaRepository;

public class AreaService {

    private final AreaRepository areaRepository;

    public AreaService(AreaRepository areaRepository) {
        this.areaRepository = areaRepository;
    }

    public List<Area> getAllAreas() {
        return Collections.emptyList();
    }

    public void createArea(String name) {
        // TODO: implement validation, rules and repository calls.
    }
}
