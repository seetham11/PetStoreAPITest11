package com.petstore.tests;

import com.github.javafaker.Faker;
import com.petstore.base.BaseTest;
import com.petstore.endpoints.PetEndPoints;
import com.petstore.payloads.Pet;
import com.petstore.utils.PetUtils;
import io.restassured.response.Response;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.Collections;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;

public class APITests extends BaseTest {

    Faker faker=new Faker();
    Pet petPayload=new Pet();
    enum Status { available, pending, sold};

    int petId;

    @BeforeClass
    public void setupData()
    {
        petPayload.setId(faker.idNumber().hashCode());
        petPayload.setName("Test1");
        petPayload.setStatus(Status.available.toString());
        petPayload.setPhotoUrls(Collections.singletonList("https://example.com/photo.jpg"));
//        petPayload.setMetaData("dog1");
    }

    @Test(priority = 0)
    public void testPostPet() throws InterruptedException {


        Response postResponse = PetEndPoints.createPet(petPayload);
        System.out.println(postResponse);
        postResponse.then().log().all();

        petId = this.petPayload.getId();
        Assert.assertEquals(postResponse.getStatusCode(),200);

    }

    @Test(priority = 1)
    public void testGetPetById()
    {

        PetUtils.waitForPetToBeAvailable(petId,10);

        Response getResponse = PetEndPoints.getPetById(petId);
        getResponse.then().log().all();

        Assert.assertEquals(getResponse.getStatusCode(),200);
    }

    @Test(priority = 2)
    public void testUpdatePet()
    {
        petPayload.setName("New name");
        petPayload.setStatus(String.valueOf(Status.sold));
        petPayload.setPhotoUrls(List.of("http://example.com/photo.jpg"));

        System.out.println("The updated Pet Id is : " + petId);
        Response putResponse = PetEndPoints.updataPet(petId, petPayload);
        putResponse.then().log().all();

        // Verify if the data is updated properly
        Response updatedResponse = PetEndPoints.getPetById(petId);
        updatedResponse.then().log().all();

        Assert.assertEquals(updatedResponse.statusCode(),200);
        Assert.assertEquals(putResponse.jsonPath().getString("name"),"New name");
        Assert.assertEquals(putResponse.jsonPath().getString("status"),String.valueOf(Status.sold));
    }

    @Test(priority = 4)
    public void testDeletePet()
    {

        Response deleteResponse = PetEndPoints.deletePetById(petId);
        deleteResponse.then().log().all();

        // Verify if the data is deleted properly
        Response afterDeleteResponse = PetEndPoints.getPetById(petId);
        afterDeleteResponse.then().log().all();

        Assert.assertEquals(afterDeleteResponse.jsonPath().getString("message"), "not found");
    }

    @Test(priority = 3)
    public void testGetPetByStatus()
    {
        Response getResponse = PetEndPoints.getPetByStatus(String.valueOf(Status.available));
        getResponse.then().log().all();

        Assert.assertEquals(getResponse.statusCode(),404);

    }

    @Test(priority = 5)
    public void testNonExistsPet() {
        int invalidPetId = 999999999;

        Response response = PetEndPoints.getPetById(invalidPetId);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 404, "Expected 404 for non-existent pet");
    }
}
