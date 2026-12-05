package com.qa.api.gorest.tests;

import java.io.File;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.api.Constants.AuthType;
import com.qa.api.Manager.ConfigManager;
import com.qa.api.Utils.CsvUtil;
import com.qa.api.Utils.ExcelUtil;
import com.qa.api.Utils.StringUtils;
import com.qa.api.base.BaseTest;
import com.qa.api.pojo.User;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

@Epic("EP 100 -- Create User feature for Go Rest API")
@Feature("FF 50 - create user with POST calls")
@Story("US 200 - Create user with json, pojo and file")
public class CreateUserTest extends BaseTest{
	
	@Test
	public void CreateAUserTest() {
		
		String UserJson ="{\r\n"
				+ "    \"name\": \"Mamatha\",\r\n"
				+ "    \"gender\": \"Female\",\r\n"
				+ "    \"email\": \"Mamatha1.m@gamail.com\",\r\n"
				+ "    \"status\": \"active\"\r\n"
				+ "}";
		
	Response response =	restclient.Post(BASE_URL_GOREST, GOREST_USER_ENDPOINTS, UserJson, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
	
	Assert.assertEquals(response.statusCode(),201);
		
		
	}
	
	@BeforeClass
	public void goRestTokenSetup() {
		
		ConfigManager.set("BearerToken", "b4f22d8fdc19bd5a2b2bccfcd5baa38a23fdc16039b32e65ffc9babe44c65544");
	}

	
	
	@DataProvider
	public Object[][] Userdata(){
		
		return new Object[][]{
			
			{"koushal","male","active"},
			{"veni","female","active"},
			{"gnanaprakash","male","inactive"},
			{"lavanya","female","inactive"}
			
			
		};
	}
	
	@DataProvider
	public Object[][] getUserSheetData(){
		
		return ExcelUtil.readData("CreateUserDataSheet");
	}
	
	@DataProvider
	public Object[][] getUserCSVData(){
		
		return CsvUtil.csvData("testData");
	}
	
	@Owner("Naveen Khunteta")
	@Description("create a user using POST call with POJO class, get the data from CSV..")
	@Severity(SeverityLevel.CRITICAL)
	@Test(dataProvider="getUserCSVData")
	public void CreateUserWithPojoTest(String name,String gender,String Status) {
		
		//User user = new User("Maruthi","Maruthi.m@gmail.com" ,"MALE", "active");
		//We can also use Builder pattern Instead of normally creating the object like above.
		
	   User user = User.builder().name(name).email(StringUtils.getRandomEmailId())
			   .status(Status).gender(gender).build();
		
	
		
	Response response =	restclient.Post(BASE_URL_GOREST, GOREST_USER_ENDPOINTS, user, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
	ChainTestListener.log(response.getBody().asString());
	ChainTestListener.log("Status code :" +response.statusCode());
	ChainTestListener.log(response.getHeaders().get("Content-Type").getValue());
	
	Assert.assertEquals(response.statusCode(),201);
	Assert.assertEquals(response.jsonPath().getString("name"),user.getName()); //7671887236
	Assert.assertNotNull(response.jsonPath().getString("id"));
		
		
	}
	
	@Test
	public void CreateUserWithJsonFileTest() {
		
		File UserFile = new File("./src/test/resources/jsons/user.json");
		
		
	Response response =	restclient.Post(BASE_URL_GOREST, GOREST_USER_ENDPOINTS,UserFile, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
	
	Assert.assertEquals(response.statusCode(),201);
	Assert.assertEquals(response.jsonPath().getString("name"), "LittleFlower");
	Assert.assertNotNull(response.jsonPath().getString("id"));
		
		
	}

}
