package com.api.utils;

import static com.api.constants.Role.*;

import static com.api.utils.ConfigManager.*;
import com.api.constants.Role;
import com.api.pojo.UserCredentials;
import static org.hamcrest.Matchers.*;

import static io.restassured.http.ContentType.*;

import java.io.IOException;

import static io.restassured.RestAssured.*;

public class AuthTokenProvider {

    private AuthTokenProvider(){
        //private constructor
    };

    public static String getToken(Role role) throws IOException {

        UserCredentials userCredentials = null;
        if (role == FD){
            userCredentials = new UserCredentials("iamfd","password");
        } else if (role == SUP) {
            userCredentials = new UserCredentials("iamsup","password");
        }
        else if (role == ENG) {
            userCredentials = new UserCredentials("iameng","password");
        }
        else if (role == QC) {
            userCredentials = new UserCredentials("iamqc","password");
        }

        String token = given()
                .spec(SpecUtil.requestSpec(userCredentials))
                .and()
        .when()
                .post("login")
        .then()
                .log().ifValidationFails()
                .spec(SpecUtil.responseSpec_OK())
                .body("message",equalTo("Success"))

                .extract().body().jsonPath().getString("data.token");

        return token;
    }
}
