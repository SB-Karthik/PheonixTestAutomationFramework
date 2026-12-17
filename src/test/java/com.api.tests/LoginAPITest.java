package com.api.tests;

import com.api.pojo.UserCredentials;
import static io.restassured.module.jsv.JsonSchemaValidator.*;

import static com.api.utils.ConfigManager.*;
import org.testng.annotations.Test;

import java.io.IOException;

import static io.restassured.http.ContentType.*;
import static org.hamcrest.Matchers.*;

import static io.restassured.RestAssured.*;

public class LoginAPITest {

    @Test
    public void loginApiTest() throws IOException {

        UserCredentials userCredentials = new UserCredentials("iamfd","password");

        given()
                .baseUri(getProperty("BASE_URI"))
                .and()
                .contentType(JSON)
                .and()
                .accept(JSON)
                .and()
                .body(userCredentials)
                .log().uri()
                .log().method()
                .log().headers()
                .log().body()
        .when()
                .post("login")
            .then()
                .log().all()
                .statusCode(200)
                .time(lessThan(1000L))
                .and()
                .body("message",equalTo("Success"))
                .and()
                .body(matchesJsonSchemaInClasspath("response-schema/LoginResponseSchema.json"));

    }
}
