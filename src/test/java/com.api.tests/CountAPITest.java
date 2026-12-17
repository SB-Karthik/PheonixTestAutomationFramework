package com.api.tests;

import static io.restassured.RestAssured.*;

import static com.api.utils.ConfigManager.*;

import static io.restassured.http.ContentType.*;

import static com.api.constants.Role.*;
import static com.api.utils.AuthTokenProvider.*;

import static io.restassured.module.jsv.JsonSchemaValidator.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

import java.io.IOException;

public class CountAPITest {

    @Test
    public void verifyCountAPIResponse() throws IOException {
        given()
                .baseUri(getProperty("BASE_URI"))
                .and()
                .contentType(JSON)
                .and()
                .accept(JSON)
                .and()
                .header("Authorization", getToken(FD))
                .and()
                .log().uri()
                .log().method()
                .log().headers()
                .when()
                .get("/dashboard/count")
                .then()
                .statusCode(200)
                .log().all()
                .body("message", equalTo("Success"))
                .time(lessThan(1000L))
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
                .baseUri(getProperty("BASE_URI"))
                .contentType(JSON)
                .accept(JSON)
                .and()
                .log().uri()
                .log().method()
                .log().headers()
                .when()
                .get("/dashboard/count")
                .then()
                .statusCode(401)
                .log().all();
    }
}
