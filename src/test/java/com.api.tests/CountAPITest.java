package com.api.tests;

import static io.restassured.RestAssured.*;

import static com.api.constants.Role.*;

import static io.restassured.module.jsv.JsonSchemaValidator.*;
import static org.hamcrest.Matchers.*;

import static com.api.utils.SpecUtil.*;
import org.testng.annotations.Test;

import java.io.IOException;

public class CountAPITest {

    @Test(description = " Verifying the Count api is giving correct response", groups = {"api","smoke","regression"})
    public void verifyCountAPIResponse() throws IOException {
        given()
                .spec(requestSpecWithAuth(FD))
                .when()
                .get("/dashboard/count")
                .then()
                .spec(responseSpec_OK())
                .body("message", equalTo("Success"))
                .body("data", notNullValue())
                .body("data.size()", equalTo(3))
                .body("data.count", everyItem(greaterThanOrEqualTo(0)))
                .body("data.label", not(blankOrNullString()))
                .body(matchesJsonSchemaInClasspath("response-schema/CountAPIResponseSchema-FD.json"))
                .body("data.key", containsInAnyOrder("pending_for_delivery","created_today","pending_fst_assignment"));
    }

    @Test(description = " Verifying the Count api is giving correct status code for invalid token", groups = {"api","negative","smoke","regression"})
    public void countAPITest_MissingAuthToken() throws IOException {
        given()
                .spec(requestSpec())
                .when()
                .get("/dashboard/count")
                .then()
                .spec(responseSpec_TEXT(401));
    }
}
