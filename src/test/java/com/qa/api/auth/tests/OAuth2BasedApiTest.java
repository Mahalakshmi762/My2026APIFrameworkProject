package com.qa.api.auth.tests;


import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.qa.api.Constants.AuthType;
import com.qa.api.Manager.ConfigManager;
import com.qa.api.base.BaseTest;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class OAuth2BasedApiTest extends BaseTest{
	
	private String Accesstoken;
	
	@BeforeTest
	public void OAuth2Test() {
		
		Response response =restclient.Post(BASE_URL_OAUTH2, OAUTH2_ENDPOINTS,ConfigManager.get("clientId"),ConfigManager.get("clientSecret"),ConfigManager.get("GrantType"),ContentType.URLENC);
		String Access_token= response.jsonPath().getString("id_token");
		System.out.println("Access_token is :"+ Accesstoken);
		ConfigManager.set("BearerToken", Access_token); // Setting bearer token on the fly
		// becos - we already using the bearer token for gorest api - in the config.properties file.
		// so instead of changing to other name - we can simply set it at runtime and use it 
		//- these background things happens and save at the memory.But after test execution the value automatically deleted from memory
		
	}
	
	@Test
	public void userinfoTest() {
		
		Response response =restclient.get(BASE_URL_OAUTH2, OAUTH2_ENDPOINTS, null, null, AuthType.BEARER_TOKEN,ContentType.ANY);
		Assert.assertEquals(response.statusCode(), 200);
		
	}

}
