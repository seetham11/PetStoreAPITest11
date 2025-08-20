package com.petstore.endpoints;

import com.petstore.payloads.Pet;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.post;

public class PetEndPoints {
    public static Response createPet(Pet payload)
    {

        Response response =
                given()
                    .contentType(ContentType.JSON)
                    .accept(ContentType.JSON)
                    .body(payload)
                .when()
                    .post(Routes.post_url);

        return response;
    }

    public static Response getPetById(int petId)
    {
        Response response =
                given()
                    .pathParam("petId", petId)
                .when()
                    .post(Routes.get_url);
        return response;
    }

    public static Response updataPet(int petId, Pet Payload)
    {
        Response response = given()
                    .contentType(ContentType.JSON)
                    .accept(ContentType.JSON)
                    .body(Payload)
                .when()
                    .put(Routes.put_url)
                .then()
                    .extract().response();
        return response;
    }

    public static Response deletePetById(int petId)
    {
        Response response = given()
                    .pathParam("petId", petId)
                .when()
                    .delete(Routes.delete_url);
        return response;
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
