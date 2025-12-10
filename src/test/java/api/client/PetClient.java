package api.client;

import api.model.Pet;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class PetClient {

    private final String BASE_URL = "https://petstore.swagger.io/v2";

    public PetClient() {
        RestAssured.baseURI = BASE_URL;
    }

    public Response createPet(Pet pet) {
        return given()
                .header("Content-Type", "application/json")
                .body(pet)
                .when()
                .post("/pet")
                .then()
                .extract()
                .response();
    }

    public Response getPetById(long petId) {
        return given()
                .header("Content-Type", "application/json")
                .when()
                .get("/pet/" + petId)
                .then()
                .extract()
                .response();
    }

    public Response updatePet(Pet pet) {
        return given()
                .header("Content-Type", "application/json")
                .body(pet)
                .when()
                .put("/pet")
                .then()
                .extract()
                .response();
    }

    public Response deletePet(long petId) {
        return given()
                .header("Content-Type", "application/json")
                .when()
                .delete("/pet/" + petId)
                .then()
                .extract()
                .response();
    }
}
