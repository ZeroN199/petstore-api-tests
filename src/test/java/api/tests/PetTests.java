package api.tests;

import api.client.PetClient;
import api.model.Pet;
import api.utils.PetFactory;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestMethodOrder(MethodOrderer.DisplayName.class)
public class PetTests {

    private PetClient petClient;

    @BeforeEach
    public void setup() {
        petClient = new PetClient();
    }

    @Test
    @DisplayName("1. Create Pet")
    public void testCreatePet() {
        Pet testPet = PetFactory.createRandomPet();

        Response response = petClient.createPet(testPet);
        assertEquals(200, response.statusCode());

        Pet createdPet = response.as(Pet.class);
        assertEquals(testPet.getId(), createdPet.getId());
        assertEquals(testPet.getName(), createdPet.getName());

        // Clean up
        petClient.deletePet(testPet.getId());
    }

    @Test
    @DisplayName("2. Get Pet by ID")
    public void testGetPetById() {
        Pet testPet = PetFactory.createRandomPet();
        petClient.createPet(testPet);

        Response response = petClient.getPetById(testPet.getId());
        assertEquals(200, response.statusCode());

        Pet fetchedPet = response.as(Pet.class);
        assertEquals(testPet.getId(), fetchedPet.getId());
        assertEquals(testPet.getName(), fetchedPet.getName());

        // Clean up
        petClient.deletePet(testPet.getId());
    }

    @Test
    @DisplayName("3. Update Pet")
    public void testUpdatePet() {
        Pet testPet = PetFactory.createRandomPet();
        petClient.createPet(testPet);

        testPet.setName(testPet.getName() + "-Updated");
        Response response = petClient.updatePet(testPet);
        assertEquals(200, response.statusCode());

        Pet updatedPet = response.as(Pet.class);
        assertEquals(testPet.getName(), updatedPet.getName());

        // Clean up
        petClient.deletePet(testPet.getId());
    }

    @Test
    @DisplayName("4. Delete Pet")
    public void testDeletePet() {
        Pet testPet = PetFactory.createRandomPet();
        petClient.createPet(testPet);

        Response response = petClient.deletePet(testPet.getId());
        assertEquals(200, response.statusCode());

        // Проверяем, что питомец больше не существует
        Response getResponse = petClient.getPetById(testPet.getId());
        assertEquals(404, getResponse.statusCode());
    }
}
