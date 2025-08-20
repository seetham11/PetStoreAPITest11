package com.petstore.utils;

import com.petstore.endpoints.PetEndPoints;
import com.petstore.endpoints.Routes;
import io.restassured.response.Response;

import java.util.concurrent.TimeUnit;

import static io.restassured.RestAssured.given;
import static org.awaitility.Awaitility.await;
import static org.hamcrest.Matchers.equalTo;

public class PetUtils {

    /**
     * Waits until the pet with the given ID becomes available (returns 200 from GET /pet/{id})
     * @param petId Pet ID to wait for
     * @param timeoutSeconds Max wait time before failure
     */
    public static void waitForPetToBeAvailable(int petId, int timeoutSeconds) {

        await()
                .atMost(timeoutSeconds, TimeUnit.SECONDS)
                .pollInterval(1, TimeUnit.SECONDS)
                .ignoreExceptions()
                .untilAsserted(() -> {
                    Response response = PetEndPoints.getPetById(petId);
                    System.out.println("Polling GET /pet/" + petId + " => " + response.getStatusCode());
                    response.then().statusCode(200);
                });
    }
//        await()
//                .atMost(timeoutSeconds, TimeUnit.SECONDS)
//                .pollInterval(500, TimeUnit.MILLISECONDS)
//                .ignoreExceptions()
//                .untilAsserted(() -> {
//                    given()
//                                .pathParam("petId", petId)
//                            .when()
//                                .post(Routes.get_url)
//                            .then()
//                                .statusCode(200)
//                                .body("id", equalTo(petId));
//
//                });
//    }
}
