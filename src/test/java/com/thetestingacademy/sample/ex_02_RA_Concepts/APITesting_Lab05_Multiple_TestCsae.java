package com.thetestingacademy.sample.ex_02_RA_Concepts;

import io.restassured.RestAssured;

public class APITesting_Lab05_Multiple_TestCsae {
    public static void main(String[] args) {
        String pincode = "560012";

        RestAssured.given()
                .baseUri("https://api.zippopotam.us")
                .basePath("/IN/" +pincode)
                .given()
                .get()
                .then()
                .log().all().statusCode(200);

        pincode = "@";
        RestAssured.given()
                .baseUri("https://api.zippopotam.us")
                .basePath("/IN/" +pincode)
                .given()
                .get()
                .then()
                .log().all().statusCode(200);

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
