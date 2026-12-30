package com.api.utils;

import com.api.request.model.*;
import com.github.javafaker.Faker;

import java.util.*;

public class FakerDataGenerator {

    private static Faker faker = new Faker(new Locale("en-Ind"));
    private final static String COUNTRY = "India";
    private final static Random RANDOM = new Random();
    private final static int MST_SERVICE_LOCATION_ID = 0;
    private final static int MST_PLATFORM_ID = 2;
    private final static int MST_WARRANTY_STATUS_ID = 1;
    private final static int MST_OEM_ID = 1;
    private final static int PRODUCT_ID = 1;
    private final static int MST_MODEL_ID = 1;

    private final static int VALID_PROBLEM_ID[] = {1,2,3,4,5,6,7,8,9,10,11,12,15,16,17,19,20,22,24,26,27,28,29};

    private FakerDataGenerator(){

    }

    public static CreateJobPayload generateFakerCreateJobData(){

        Customer customer = generateFakeCustomerData();
        CustomerAddress customerAddress = generateFakeCustomerAddressData();
        CustomerProduct customerProduct = generateFakeCustomerProductData();
        List<Problems> problemsList = generateFakeProblrmList();

        CreateJobPayload payload = new CreateJobPayload(MST_SERVICE_LOCATION_ID, MST_PLATFORM_ID,MST_WARRANTY_STATUS_ID,MST_OEM_ID,customer,customerAddress,customerProduct,problemsList);
        return payload;
    }

    public static Iterator<CreateJobPayload> generateFakerCreateJobData(int count){
        List<CreateJobPayload> payloadList = new ArrayList<CreateJobPayload>();
        for (int i = 1; i <= count; i++) {

            Customer customer = generateFakeCustomerData();
            CustomerAddress customerAddress = generateFakeCustomerAddressData();
            CustomerProduct customerProduct = generateFakeCustomerProductData();
            List<Problems> problemsList = generateFakeProblrmList();

            CreateJobPayload payload = new CreateJobPayload(MST_SERVICE_LOCATION_ID, MST_PLATFORM_ID, MST_WARRANTY_STATUS_ID, MST_OEM_ID, customer, customerAddress, customerProduct, problemsList);
            payloadList.add(payload);
        }
        return payloadList.iterator();
    }


    private static Customer generateFakeCustomerData() {
        String fName = faker.name().firstName();
        String lName = faker.name().lastName();
        String mobileNumber = faker.numerify("703#######");
        String altMobileNumber = faker.numerify("703#######");
        String customerEmailAddress = faker.internet().emailAddress();
        String altCustomerEmailAddress = faker.internet().emailAddress();

        Customer customer = new Customer(fName,lName,mobileNumber,altMobileNumber,customerEmailAddress,altCustomerEmailAddress);
        return customer;
    }

    private static CustomerAddress generateFakeCustomerAddressData() {
        String flatNumber =  faker.numerify("###");
        String apartmentName = faker.address().streetName();
        String streetName = faker.address().streetName();
        String landMark = faker.address().streetName();
        String area = faker.address().streetName();
        String pinCode =  faker.numerify("#####");
        String state = faker.address().state();

        CustomerAddress customerAddress = new CustomerAddress(flatNumber,apartmentName,streetName,landMark,area,pinCode, COUNTRY,state);
        return customerAddress;
    }

    private static CustomerProduct generateFakeCustomerProductData() {
        String dop = DateTimeUtil.getTimeWithDaysAgo(10);
        String imeiSerialNumber = faker.numerify("###############");
        String popUrl = faker.internet().url();

        CustomerProduct customerProduct = new CustomerProduct(dop, imeiSerialNumber,imeiSerialNumber,imeiSerialNumber,popUrl,PRODUCT_ID,MST_MODEL_ID);
        return customerProduct;
    }

    private static List<Problems> generateFakeProblrmList() {
        int count = RANDOM.nextInt(3)+1;
        int randomIndex;
        String fakeRemark;
        List<Problems> problemsList = new ArrayList<Problems>();
        Problems problems;

        for (int i = 1; i <= count ; i++) {
            fakeRemark = faker.lorem().sentence(3);
            randomIndex = RANDOM.nextInt(VALID_PROBLEM_ID.length);
            problems = new Problems(VALID_PROBLEM_ID[randomIndex], fakeRemark);
            problemsList.add(problems);

        }

        return problemsList;
    }

}
