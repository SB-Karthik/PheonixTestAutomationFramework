package com.api.tests;

import static io.restassured.RestAssured.*;

import static com.api.utils.ConfigManager.*;

import com.api.constants.Role;
import com.api.pojo.*;
import com.api.utils.AuthTokenProvider;
import com.api.utils.SpecUtil;
import io.restassured.http.ContentType;
import org.checkerframework.checker.units.qual.C;
import org.testng.annotations.Test;

import java.io.IOException;

public class CreateJobAPITest {


    @Test
    public void createJobAPITest() throws IOException {
        Customer customer = new Customer("Jatin","Sharama","928272819","","tetstsu@gmail.com","");
        CustomerAddress customerAddress = new CustomerAddress("K 201","Sujatha","Brindavan","InOrbit","mumbai","433301","India","Maharashtra");
        CustomerProduct customerProduct = new CustomerProduct("2026-08-31T18:30:00.000Z","107405703739444","107405703739444","107405703739444","2026-08-31T18:30:00.000Z",1,1);
        Problems problems = new Problems(1,"Battery Issue");
        Problems[] problemsArray = new Problems[1];
        problemsArray[0]=problems;
        CreateJobPayload createJobPayload = new CreateJobPayload(0,2,1,1,customer,customerAddress,customerProduct,problemsArray);



        given()
                .spec(SpecUtil.requestSpecWithAuth(Role.FD, createJobPayload))
                .when()
                .post("job/create")
                .then()
                .spec(SpecUtil.responseSpec_OK());
    }
}
