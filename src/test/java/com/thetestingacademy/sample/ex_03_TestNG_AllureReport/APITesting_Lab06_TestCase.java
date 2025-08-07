package com.thetestingacademy.sample.ex_03_TestNG_AllureReport;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class APITesting_Lab06_TestCase {

    String pincode;

    @Test
        // valid pincode
    public void Test_tc1_pincode_valid(){
        pincode = "560016";
        RestAssured.given()
                .baseUri("https://api.zippopotam.us")
                .basePath("/IN/" +pincode)
                .given()
                .get()
                .then()
                .log().all().statusCode(200);

    }

    @Test
// any special character - @ # ! % $ & *
    public void Test_tc2_pincode_invalid(){
        pincode = "@";

        RestAssured.given()
                .baseUri("https://api.zippopotam.us")
                .basePath("/IN/" +pincode)
                .given()
                .get()
                .then()
                .log().all().statusCode(200);

    }
    @Test
// " " blank as pincode
    public void Test_tc3_pincode_invalid(){
        pincode = " ";
        RestAssured.given()
                .baseUri("https://api.zippopotam.us")
                .basePath("/USA/" +pincode)
                .given()
                .get()
                .then()
                .log().all().statusCode(200);

    }
}
