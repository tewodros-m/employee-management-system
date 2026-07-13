package com.company.ems.resource;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

import io.quarkus.test.junit.QuarkusTest;

@QuarkusTest
public class DepartmentResourceTest {

    @Test
    public void shouldReturnDepartments() {
        given()
                .when()
                .get("/api/v1/departments")
                .then()
                .statusCode(200);
    }

}
