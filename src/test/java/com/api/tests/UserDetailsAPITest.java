package com.api.tests;


import static com.api.constants.Role.*;

import com.api.utils.SpecUtil;
import static io.restassured.module.jsv.JsonSchemaValidator.*;
import org.testng.annotations.Test;

import java.io.IOException;

import static io.restassured.RestAssured.*;

@Test(description = "Verify the USerDetails API Response is shown correctly", groups = {"api","smoke","regression"})
public class UserDetailsAPITest {
    public void userDetailsAPITest() throws IOException {

        given()
                .spec(SpecUtil.requestSpecWithAuth(FD))
        .when()
                .get("userdetails")
        .then()
                .spec(SpecUtil.responseSpec_OK())
                .and()
                .body(matchesJsonSchemaInClasspath("response-schema/UserDetailsFDResponseSchema.json"))
                .and();

    }

}
