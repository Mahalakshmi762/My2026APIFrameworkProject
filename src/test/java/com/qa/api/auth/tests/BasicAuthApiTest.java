package com.qa.api.auth.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.api.Constants.AuthType;
import com.qa.api.base.BaseTest;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class BasicAuthApiTest extends BaseTest{
	
	@Test
	public void BasicAuthTest() {
		
		Response response =restclient.get(BASE_URL_HEROKU_APP_BASIC_AUTH, HEROKU_BASIC_AUTH_ENDPOINTS, null, null, AuthType.BASIC_AUTH, ContentType.ANY);
		Assert.assertEquals(response.statusCode() , 200);
		Assert.assertTrue(response.getBody().asString().contains("Congratulations! You must have the proper credentials."));
		
	}
	
	
	
	

}
