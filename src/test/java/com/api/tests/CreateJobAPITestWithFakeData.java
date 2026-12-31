package com.api.tests;

import com.api.constants.*;
import com.api.request.model.*;
import com.api.utils.FakerDataGenerator;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

import static com.api.utils.SpecUtil.requestSpecWithAuth;
import static com.api.utils.SpecUtil.responseSpec_OK;
import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.startsWith;

public class CreateJobAPITestWithFakeData {

    private static final String COUNTRY = "India";

    private CreateJobPayload createJobPayload;

    @BeforeMethod(description = "Creating Create job api payload")
    public void setUp(){
        createJobPayload = FakerDataGenerator.generateFakerCreateJobData();
    }

    @Test(description = " Verifying the Create job api is able to create Inwarranty job", groups = {"api","smoke","regression"})
    public void createJobAPITest() throws IOException {

        given()
                .spec(requestSpecWithAuth(Role.FD, createJobPayload))
                .when()
                .post("job/create")
                .then()
                .spec(responseSpec_OK())
                .body(matchesJsonSchemaInClasspath("response-schema/CreateJobAPIResponseShema.json"))
                .body("message", equalTo("Job created successfully. "))
                .body("data.mst_service_location_id", equalTo(1))
                .body("data.job_number", startsWith("JOB_"))
                ;
    }
}
