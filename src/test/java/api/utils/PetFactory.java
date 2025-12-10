package api.utils;

import api.model.Category;
import api.model.Pet;
import api.model.Tag;

import java.util.Collections;
import java.util.concurrent.atomic.AtomicLong;

public class PetFactory {

    private static final AtomicLong idCounter = new AtomicLong(System.currentTimeMillis());

    public static Pet createRandomPet() {
        long id = idCounter.getAndIncrement();
        Category category = new Category(id, "Category-" + id);
        Tag tag = new Tag(id, "Tag-" + id);

        return new Pet(
                id,
                category,
                "Pet-" + id,
                Collections.singletonList("https://example.com/photo/" + id),
                Collections.singletonList(tag),
                "available"
        );
    }
}
