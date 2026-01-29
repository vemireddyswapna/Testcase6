package com.exaample.DeleteEmployee;

	import static io.restassured.RestAssured.*;
	import static org.hamcrest.Matchers.*;

	import org.testng.annotations.Test;

	public class DeleteEmployee {

	    @Test
	    public void TC_EMP_DEL_01_DeleteEmployeeById() {

	        // Base URL
	        baseURI = "http://localhost:8080";

	        // DELETE request
	        given()
	            .queryParam("id", 2)
	        .when()
	            .delete("/employees")
	        .then()
	            .statusCode(200)
	            .body(containsString("Employee Deleted"));

	        System.out.println("Employee deleted successfully");
	    }
	}
