package com.qa.api.gorest.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.api.Constants.AuthType;
import com.qa.api.Manager.ConfigManager;
import com.qa.api.Utils.ObjectMapperUtil;
import com.qa.api.Utils.StringUtils;
import com.qa.api.base.BaseTest;
import com.qa.api.pojo.User;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreateUserWithDeserializationTest extends BaseTest{
	
	@BeforeClass
	public void goRestTokenSetup() {
		
		ConfigManager.set("BearerToken", "b4f22d8fdc19bd5a2b2bccfcd5baa38a23fdc16039b32e65ffc9babe44c65544");
	}
	
	@Test
	public void getAUserTest() {
		
		//POST :
		
		User user = new User(null,"Tom",StringUtils.getRandomEmailId(),"male","active");
		
		Response response = restclient.Post(BASE_URL_GOREST, GOREST_USER_ENDPOINTS,user,null,null,AuthType.BEARER_TOKEN,ContentType.JSON);
		
		Assert.assertEquals(response.jsonPath().getString("name") , "Tom");
		
		int userId = response.jsonPath().getInt("id");
		System.out.println("User Id is : "+userId);
		
		//Get :
		
		Response getresponse =
		restclient.get(BASE_URL_GOREST, GOREST_USER_ENDPOINTS+"/"+userId, null, null, AuthType.BEARER_TOKEN,ContentType.JSON);
		
		// response Json ----> POJO :
		
		User userResponse = ObjectMapperUtil.deserialize(getresponse,User.class);
		
		Assert.assertEquals(userResponse.getId() , userId);
		Assert.assertEquals(userResponse.getName() , user.getName());
		Assert.assertEquals(userResponse.getEmail() , user.getEmail());
		Assert.assertEquals(userResponse.getStatus() , user.getStatus());
		Assert.assertEquals(userResponse.getGender() , user.getGender());
		
		
		
		
	}

}
