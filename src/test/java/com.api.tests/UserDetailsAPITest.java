package com.api.tests;

import static com.api.utils.AuthTokenProvider.*;

import static com.api.constants.Role.*;
import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.testng.annotations.Test;

import static com.api.utils.ConfigManager.*;
import java.io.IOException;

import static org.hamcrest.Matchers.*;

import static io.restassured.RestAssured.*;

@Test
public class UserDetailsAPITest {
    public void userDetailsAPITest() throws IOException {

        Header authHeader = new Header("Authorization", getToken(FD));

        given()
                .baseUri(getProperty("BASE_URI"))
                .and()
                .header(authHeader)
                .accept(ContentType.JSON)
                .log().uri()
                .log().body()
                .log().method()
                .log().headers()
        .when()
                .get("userdetails")
        .then()
                .log().all()
                .statusCode(200)
                .time(lessThan(1000L))
                .and()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-schema/UserDetailsFDResponseSchema.json"))
                .and();

    }


}
