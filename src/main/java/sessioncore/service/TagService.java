package sessioncore.service;

import java.util.Collections;
import java.util.List;
import sessioncore.model.Tag;
import sessioncore.repository.TagRepository;

public class TagService {

    private final TagRepository tagRepository;

    public TagService(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    public List<Tag> getAllTags() {
        return Collections.emptyList();
    }

    public void createTag(String name, int areaId) {
        // TODO: implement validation, rules and repository calls.
    }
}
