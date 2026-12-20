package com.api.tests;

import static io.restassured.RestAssured.*;
import static com.api.constants.Product.*;
import static com.api.utils.DateTimeUtil.*;
import static com.api.utils.SpecUtil.*;
import static io.restassured.module.jsv.JsonSchemaValidator.*;
import static org.hamcrest.Matchers.*;

import com.api.constants.*;
import com.api.request.model.*;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CreateJobAPITest {

    CreateJobPayload createJobPayload;

    @BeforeMethod(description = "Creating Create job api payload")
    public void setUp(){
        Customer customer = new Customer("Jatin","Sharama","928272819","","tetstsu@gmail.com","");
        CustomerAddress customerAddress = new CustomerAddress("K 201","Sujatha","Brindavan","InOrbit","Mumbai","433301","India","Maharashtra");
        CustomerProduct customerProduct = new CustomerProduct(getTimeWithDaysAgo(10),"107405703739413","107405703739413","107405703739413",getTimeWithDaysAgo(10), NEXUS_2.getCode(), Model.NEXUS_2_BLUE.getCode());
        Problems problems = new Problems(Problem.SMARTPHONE_IS_RUNNING_SLOW.getCode(),"Battery Issue");
        List<Problems> problemsList = new ArrayList<Problems>();
        problemsList.add(problems);
        createJobPayload = new CreateJobPayload(ServiceLocation.SERVICE_LOCATION_A.getCode(), Platform.FRONT_DESK.getCode(), Warranty_Status.IN_WARRANTY.getCode(), OEM.GOOGLE.getCode(), customer,customerAddress,customerProduct,problemsList);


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
