package com.petstore.endpoints;

import com.petstore.payloads.Pet;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class PetEndPoints {
    public static Response createPet(Pet payload)
    {

        Response postPetResponse =
                given()
                    .contentType(ContentType.JSON)
                    .accept(ContentType.JSON)
                    .body(payload)
                .when()
                    .post(Routes.post_url);

        return postPetResponse;
    }

    public static Response getPetById(int petId)
    {
        Response getPetResponse =
                given()
                    .pathParam("petId", petId)
                .when()
                    .post(Routes.get_url);
        return getPetResponse;
    }

    public static Response updataPet(int petId, Pet Payload)
    {
        Response updateResponse = given()
                    .contentType(ContentType.JSON)
                    .accept(ContentType.JSON)
                    .body(Payload)
                .when()
                    .put(Routes.put_url)
                .then()
                    .extract().response();
        return updateResponse;
    }

    public static Response deletePetById(int petId)
    {
        Response deleteResponse = given()
                    .pathParam("petId", petId)
                .when()
                    .delete(Routes.delete_url);
        return deleteResponse;
    }

    public static Response getPetByStatus(String status)
    {
        Response getByStatusResponse =
                given()
                        .queryParam("status", status)
                        .when()
                        .post(Routes.base_url + "/findByStatus");
        return getByStatusResponse;
    }
}
