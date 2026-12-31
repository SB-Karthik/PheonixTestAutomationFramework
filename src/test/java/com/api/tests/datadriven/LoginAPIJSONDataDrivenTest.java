package com.api.tests.datadriven;

import com.api.request.model.UserCredentials;
import com.api.utils.SpecUtil;
import com.dataproviders.api.bean.UserBean;
import org.testng.annotations.Test;

import java.io.IOException;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;

public class LoginAPIJSONDataDrivenTest {


    @Test(description = "Verifying if login api is working for FD user",
            groups = {"api","datadriven","regression"},
            dataProviderClass = com.dataproviders.DataProviderUtils.class,
            dataProvider = "LoginAPIJsonDataProvider")
    public void loginApiTest(UserCredentials userCredentials){

        try {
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
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
