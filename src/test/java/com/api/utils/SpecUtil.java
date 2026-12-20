package com.api.utils;


import com.api.constants.Role;
import com.api.pojo.UserCredentials;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import static io.restassured.http.ContentType.*;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static org.hamcrest.Matchers.*;

import java.io.IOException;

import static com.api.utils.ConfigManager.*;

public class SpecUtil {

    public static RequestSpecification requestSpec() throws IOException {
        // To take care of the common request section
        RequestSpecification requestSpecification = new RequestSpecBuilder()
                .setBaseUri(getProperty("BASE_URI"))
                .setContentType(JSON)
                .setAccept(JSON)
                .log(LogDetail.URI)
                .log(LogDetail.METHOD)
                .log(LogDetail.HEADERS)
                .log(LogDetail.BODY)
                .build();

        return requestSpecification;
    }

    public static RequestSpecification requestSpec(Object payload) throws IOException {
        // To take care of the common request section
        RequestSpecification requestSpecification = new RequestSpecBuilder()
                .setBaseUri(getProperty("BASE_URI"))
                .setContentType(JSON)
                .setAccept(JSON)
                .setBody(payload)
                .log(LogDetail.URI)
                .log(LogDetail.METHOD)
                .log(LogDetail.HEADERS)
                .log(LogDetail.BODY)
                .build();

        return requestSpecification;
    }

    public static RequestSpecification requestSpecWithAuth(Role role) throws IOException {
        RequestSpecification requestSpecification = new RequestSpecBuilder()
                .setBaseUri(getProperty("BASE_URI"))
                .setContentType(JSON)
                .setAccept(JSON)
                .addHeader("Authorization",AuthTokenProvider.getToken(role))
                .log(LogDetail.URI)
                .log(LogDetail.METHOD)
                .log(LogDetail.HEADERS)
                .log(LogDetail.BODY)
                .build();

        return requestSpecification;
    }

    public static RequestSpecification requestSpecWithAuth(Role role, Object payload) throws IOException {
        RequestSpecification requestSpecification = new RequestSpecBuilder()
                .setBaseUri(getProperty("BASE_URI"))
                .setContentType(JSON)
                .setAccept(JSON)
                .addHeader("Authorization",AuthTokenProvider.getToken(role))
                .setBody(payload)
                .log(LogDetail.URI)
                .log(LogDetail.METHOD)
                .log(LogDetail.HEADERS)
                .log(LogDetail.BODY)
                .build();

        return requestSpecification;
    }


    public static ResponseSpecification responseSpec_OK(){

        ResponseSpecification responseSpecification = new ResponseSpecBuilder()
                .expectContentType(JSON)
                .expectStatusCode(200)
                .expectResponseTime(lessThan(2000L))
                .log(LogDetail.ALL)
                .build();

        return responseSpecification;
    }

    public static ResponseSpecification responseSpec_JSON(int statusCode){

        ResponseSpecification responseSpecification = new ResponseSpecBuilder()
                .expectContentType(JSON)
                .expectStatusCode(statusCode)
                .expectResponseTime(lessThan(2000L))
                .log(LogDetail.ALL)
                .build();

        return responseSpecification;
    }

    public static ResponseSpecification responseSpec_TEXT(int statusCode){

        ResponseSpecification responseSpecification = new ResponseSpecBuilder()
                .expectStatusCode(statusCode)
                .expectResponseTime(lessThan(2000L))
                .log(LogDetail.ALL)
                .build();

        return responseSpecification;
    }

}
