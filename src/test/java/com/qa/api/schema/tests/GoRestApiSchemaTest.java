package com.qa.api.schema.tests;


import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.api.Constants.AuthType;
import com.qa.api.Manager.ConfigManager;
import com.qa.api.Utils.SchemaValidator;
import com.qa.api.Utils.StringUtils;
import com.qa.api.base.BaseTest;
import com.qa.api.pojo.User;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GoRestApiSchemaTest extends BaseTest{
	
	@BeforeClass
	public void goRestTokenSetup() {
		
		ConfigManager.set("BearerToken", "b4f22d8fdc19bd5a2b2bccfcd5baa38a23fdc16039b32e65ffc9babe44c65544");
	}
	
	@Test
	public void getUsersApiSchemaTest() {
		Response response =restclient.get(BASE_URL_GOREST,GOREST_USER_ENDPOINTS, null, null, AuthType.BEARER_TOKEN,ContentType.ANY);
		Assert.assertTrue(SchemaValidator.ValidateSchema(response,"getUsersSchema.json"));
	}
	
	@Test
	public void CreateUserApiSchemaTest() {
		
		User user = User.builder()
				.name("Ramyashree")
				.email(StringUtils.getRandomEmailId())
				.status("active").gender("Female").build();
		 
		Response response =restclient.Post(BASE_URL_GOREST, GOREST_USER_ENDPOINTS, user, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertTrue(SchemaValidator.ValidateSchema(response,"CreateAUser.json"));
	}

}
