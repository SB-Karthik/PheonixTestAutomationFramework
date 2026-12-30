package com.api.utils;

import com.api.request.model.*;
import com.github.javafaker.Faker;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class FakerDemo {

    private static final String COUNTRY = "India";

    public static void main(String[] args) {

        Faker faker = new Faker(new Locale("en-Ind"));

        String fName = faker.name().firstName();
        String lName = faker.name().lastName();
        String mobileNumber = faker.numerify("703#######");
        String altMobileNumber = faker.numerify("703#######");
        String customerEmailAddress = faker.internet().emailAddress();
        String altCustomerEmailAddress = faker.internet().emailAddress();

        Customer customer = new Customer(fName,lName,mobileNumber,altMobileNumber,customerEmailAddress,altCustomerEmailAddress);

        String flatNumber =  faker.numerify("###");
        String apartmentName = faker.address().streetName();
        String streetName = faker.address().streetName();
        String landMark = faker.address().streetName();
        String area = faker.address().streetName();
        String pinCode =  faker.numerify("#####");
        String state = faker.address().state();

        CustomerAddress customerAddress = new CustomerAddress(flatNumber,apartmentName,streetName,landMark,area,pinCode, COUNTRY,state);

        String dop = DateTimeUtil.getTimeWithDaysAgo(10);
        String imeiSerialNumber = faker.numerify("###############");
        String popUrl = faker.internet().url();

        CustomerProduct customerProduct = new CustomerProduct(dop, imeiSerialNumber,imeiSerialNumber,imeiSerialNumber,popUrl,1,1);

        String fakeRemark = faker.lorem().sentence(5);
        // I want  generate Random number b/w 1 to 27

        Random random = new Random();
        int problemId = random.nextInt((27)+1);
        Problems problems = new Problems(problemId, fakeRemark);

        List<Problems> problemsList = new ArrayList<Problems>();
        problemsList.add(problems);

        CreateJobPayload payload = new CreateJobPayload(0,2,1,1,customer,customerAddress,customerProduct,problemsList);

    }
}
