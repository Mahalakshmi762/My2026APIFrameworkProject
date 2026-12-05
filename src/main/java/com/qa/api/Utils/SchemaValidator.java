package com.qa.api.Utils;

import io.restassured.response.Response;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class SchemaValidator {
	
	public static boolean ValidateSchema(Response response ,String  SchemaFileName) {
		
		try {

			response.then().assertThat().body(matchesJsonSchemaInClasspath(SchemaFileName));
			System.out.println("Schema Validation is passed for :" + SchemaFileName);
			return true;
		} catch (Exception e) {

			System.out.println("Schema Validation is Failed for :" + SchemaFileName);
			System.out.println("Reason: " + e.getMessage());
			return false;

		}
		
		
	}

}
