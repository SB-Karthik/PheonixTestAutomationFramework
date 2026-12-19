package com.api.tests;

import static io.restassured.RestAssured.*;

import static com.api.utils.ConfigManager.*;

import static com.api.constants.Role.*;
import static com.api.utils.AuthTokenProvider.*;

import static io.restassured.http.ContentType.*;
import static org.hamcrest.Matchers.*;

import static io.restassured.module.jsv.JsonSchemaValidator.*;
import org.testng.annotations.Test;

import java.io.IOException;

public class MasterAPITest {

    @Test
    public void MasterAPITest() throws IOException {
        given()
                .baseUri(getProperty("BASE_URI"))
                .and()
                .header("Authorization", getToken(FD))
                .contentType(JSON)
                .accept(JSON)
                .log().uri()
                .log().method()
                .log().headers()
                .when()
                .post("master")
                .then()
                .statusCode(200)
                .body("message", equalTo("Success"))
                .time(lessThan(2000L))
                .body("data", notNullValue())
                .body("data",hasKey("mst_oem"))
                .body("data", hasKey("mst_model"))
                .body("$",hasKey("message"))
                .body("$",hasKey("data"))
                .body("data.mst_oem.size()", equalTo(2))
                .body("data.mst_model.size()", greaterThanOrEqualTo(0))
                .body("data.mst_oem.id", everyItem(notNullValue()))
                .body("data.mst_model.id", everyItem(notNullValue()))
                .body(matchesJsonSchemaInClasspath("response-schema/MasterAPIResponseSchema.json"))
                ;
    }

    @Test
    public void invalidTokenMasterAPITest() throws IOException {
        given()
                .baseUri(getProperty("BASE_URI"))
                .and()
                .contentType(JSON)
                .accept(JSON)
                .log().uri()
                .log().method()
                .log().headers()
                .when()
                .post("master")
                .then()
                .statusCode(401);
    }

}
