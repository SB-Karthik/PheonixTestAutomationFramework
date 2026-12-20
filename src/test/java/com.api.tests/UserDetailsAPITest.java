package com.api.tests;


import static com.api.constants.Role.*;

import com.api.utils.SpecUtil;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.testng.annotations.Test;

import java.io.IOException;

import static io.restassured.RestAssured.*;

@Test
public class UserDetailsAPITest {
    public void userDetailsAPITest() throws IOException {

        given()
                .spec(SpecUtil.requestSpecWithAuth(FD))
        .when()
                .get("userdetails")
        .then()
                .spec(SpecUtil.responseSpec_OK())
                .and()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-schema/UserDetailsFDResponseSchema.json"))
                .and();

    }

}
