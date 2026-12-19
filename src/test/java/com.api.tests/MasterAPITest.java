package com.api.tests;

import static io.restassured.RestAssured.*;

import static com.api.constants.Role.*;

import static org.hamcrest.Matchers.*;

import static io.restassured.module.jsv.JsonSchemaValidator.*;

import com.api.utils.SpecUtil;
import org.testng.annotations.Test;

import java.io.IOException;

public class MasterAPITest {

    @Test
    public void MasterAPITest() throws IOException {
        given()
                .spec(SpecUtil.requestSpecWithAuth(FD))
            .when()
                .post("master")
            .then()
                .spec(SpecUtil.responseSpec_OK())
                .body("message", equalTo("Success"))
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
                .spec(SpecUtil.requestSpec())
                .when()
                .post("master")
                .then()
                .spec(SpecUtil.responseSpec_TEXT(401));
    }

}
