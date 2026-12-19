package com.api.tests;

import static io.restassured.RestAssured.*;

import static com.api.constants.Role.*;

import static io.restassured.module.jsv.JsonSchemaValidator.*;
import static org.hamcrest.Matchers.*;

import com.api.utils.SpecUtil;
import org.testng.annotations.Test;

import java.io.IOException;

public class CountAPITest {

    @Test
    public void verifyCountAPIResponse() throws IOException {
        given()
                .spec(SpecUtil.requestSpecWithAuth(FD))
                .when()
                .get("/dashboard/count")
                .then()
                .spec(SpecUtil.responseSpec_OK())
                .body("message", equalTo("Success"))
                .body("data", notNullValue())
                .body("data.size()", equalTo(3))
                .body("data.count", everyItem(greaterThanOrEqualTo(0)))
                .body("data.label", not(blankOrNullString()))
                .body(matchesJsonSchemaInClasspath("response-schema/CountAPIResponseSchema-FD.json"))
                .body("data.key", containsInAnyOrder("pending_for_delivery","created_today","pending_fst_assignment"));
    }

    @Test
    public void countAPITest_MissingAuthToken() throws IOException {
        given()
                .spec(SpecUtil.requestSpec())
                .when()
                .get("/dashboard/count")
                .then()
                .spec(SpecUtil.responseSpec_TEXT(401));
    }
}
