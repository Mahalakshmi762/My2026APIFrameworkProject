package com.qa.api.gorest.tests;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.api.Constants.AuthType;
import com.qa.api.base.BaseTest;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GetUserTest extends BaseTest {
	
	@Test
	public void getUsersTest() {
		
		Response response =restclient.get(BASE_URL_GOREST, GOREST_USER_ENDPOINTS, null, null, AuthType.BEARER_TOKEN,ContentType.JSON);
		
		Assert.assertEquals(response.statusCode(), 200);
		Assert.assertTrue(response.statusLine().contains("OK"));
	}
	
	@Test
public void getAllUsersWithQueryParamTest() {
		
		Map<String,String> queryMap = new HashMap<String,String>();
		queryMap.put("name", "naveen");
		queryMap.put("status", "active");
		
		
		
		Response response =restclient.get(BASE_URL_GOREST, GOREST_USER_ENDPOINTS, queryMap, null, AuthType.BEARER_TOKEN,ContentType.JSON);
		
		Assert.assertEquals(response.statusCode(), 200);
		Assert.assertTrue(response.statusLine().contains("OK")); 
	}
	
	@Test
	public void getSingleUserTest() {
		
		String userId = "8331879";
		
		Response response =restclient.get(BASE_URL_GOREST, GOREST_USER_ENDPOINTS+"/"+userId, null, null, AuthType.BEARER_TOKEN,ContentType.JSON);
		
		Assert.assertEquals(response.statusCode(), 200);
		Assert.assertTrue(response.statusLine().contains("OK"));
	}
	
	
	
	

}
