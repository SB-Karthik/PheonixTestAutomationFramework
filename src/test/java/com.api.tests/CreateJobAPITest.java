package com.api.tests;

import static io.restassured.RestAssured.*;

import com.api.constants.Role;
import com.api.request.model.*;
import static com.api.utils.DateTimeUtil.*;
import com.api.utils.SpecUtil;
import io.restassured.module.jsv.JsonSchemaValidator;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CreateJobAPITest {


    @Test
    public void createJobAPITest() throws IOException {
        Customer customer = new Customer("Jatin","Sharama","928272819","","tetstsu@gmail.com","");
        CustomerAddress customerAddress = new CustomerAddress("K 201","Sujatha","Brindavan","InOrbit","mumbai","433301","India","Maharashtra");
        CustomerProduct customerProduct = new CustomerProduct(getTimeWithDaysAgo(10),"107405703739446","107405703739446","107405703739446",getTimeWithDaysAgo(10),1,1);
        Problems problems = new Problems(1,"Battery Issue");
        List<Problems> problemsList = new ArrayList<Problems>();
        problemsList.add(problems);
        CreateJobPayload createJobPayload = new CreateJobPayload(0,2,1,1,customer,customerAddress,customerProduct,problemsList);



        given()
                .spec(SpecUtil.requestSpecWithAuth(Role.FD, createJobPayload))
                .when()
                .post("job/create")
                .then()
                .spec(SpecUtil.responseSpec_OK())
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-schema/CreateJobAPIResponseShema.json"))
                .body("message", equalTo("Job created successfully. "))
                .body("data.mst_service_location_id", equalTo(1))
                .body("data.job_number", startsWith("JOB_"))
                ;
    }
}
