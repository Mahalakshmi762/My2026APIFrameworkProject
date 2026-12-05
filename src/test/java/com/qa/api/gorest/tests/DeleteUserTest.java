package com.qa.api.gorest.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.api.Constants.AuthType;
import com.qa.api.Utils.StringUtils;
import com.qa.api.base.BaseTest;
import com.qa.api.pojo.User;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class DeleteUserTest extends BaseTest {
	
	@Test
	public void DeleteUserWithPojoTest() {
		
		
		// 1. Create a User
		
	   User user = User.builder().name("Divyashree").email(StringUtils.getRandomEmailId()).status("active").gender("Female").build();
			
	Response responsePost =	restclient.Post(BASE_URL_GOREST, GOREST_USER_ENDPOINTS, user, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
	
	Assert.assertEquals(responsePost.statusCode(),201);
	Assert.assertEquals(responsePost.jsonPath().getString("name"),user.getName());
	Assert.assertNotNull(responsePost.jsonPath().getInt("id"));
	
	int User_id = responsePost.jsonPath().getInt("id");
	System.out.println("New User is is : "+User_id);
	
	//2. get the same user using User_id:
	
	Response responseGet =	restclient.get(BASE_URL_GOREST, GOREST_USER_ENDPOINTS+"/"+User_id, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
	
	Assert.assertEquals(responseGet.jsonPath().getInt("id"),User_id);
	
	//3. Delete the same user using User_id:
	
    Response responsedel =	restclient.delete(BASE_URL_GOREST, GOREST_USER_ENDPOINTS+"/"+User_id,AuthType.BEARER_TOKEN, ContentType.JSON);
	
	Assert.assertEquals(responsedel.statusCode(),204);
	
	//4. get the same user using User_id:
	
		responseGet =	restclient.get(BASE_URL_GOREST, GOREST_USER_ENDPOINTS+"/"+User_id, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		
		Assert.assertEquals(responseGet.statusCode(),404);
		Assert.assertEquals(responseGet.jsonPath().getString("message"),"Resource not found");
	
	
	

		
		
	}

}
