package com.api.tests;

import com.api.request.model.UserCredentials;
import static io.restassured.module.jsv.JsonSchemaValidator.*;

import com.api.utils.SpecUtil;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

import static org.hamcrest.Matchers.*;

import static io.restassured.RestAssured.*;

public class LoginAPITest {

    private UserCredentials userCredentials;

    @BeforeMethod(description = "Create the Payload for the Login API")
    public void setUp(){
        userCredentials = new UserCredentials("iamfd","password");
    }


    @Test(description = "Verifying if login api is working for FD user", groups = {"api","smoke","regression"})
    public void loginApiTest() throws IOException {


        given()
                .spec(SpecUtil.requestSpec(userCredentials))
                .and()
        .when()
                .post("login")
            .then()
                .spec(SpecUtil.responseSpec_OK())
                .body("message",equalTo("Success"))
                .and()
                .body(matchesJsonSchemaInClasspath("response-schema/LoginResponseSchema.json"));

    }
}
