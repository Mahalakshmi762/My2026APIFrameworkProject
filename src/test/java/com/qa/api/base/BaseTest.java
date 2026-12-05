package com.qa.api.base;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.api.Manager.ConfigManager;
import com.qa.api.client.RestClient;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;

//@Listeners(ChainTestListener.class)
public class BaseTest {
	
	protected static  String BASE_URL_GOREST;
	
	//***********************API BASED URL'S **********************
	
	//protected static final String BASE_URL_GOREST ="https://gorest.co.in";
	
	protected static final String BASE_URL_FAKE_PRODUCTS ="https://fakestoreapi.com";
	
	protected static final String BASE_URL_HEROKU_APP_BASIC_AUTH ="https://the-internet.herokuapp.com";
	
	protected static final String BASE_URL_OAUTH2 ="https://oauth.sdk42.com";
	
	protected static final String BASE_URL_GEMINI ="https://generativelanguage.googleapis.com";
	
	
	//***********************API ENDPOINTS   **********************
	
		protected static final String GOREST_USER_ENDPOINTS ="/public/v2/users";
		
		protected static final String FAKE_PRODUCTS_ENDPOINTS ="/products";
		
		protected static final String HEROKU_BASIC_AUTH_ENDPOINTS ="/basic_auth";
		
		protected static final String OAUTH2_ENDPOINTS ="/token";
		
		protected static final String GEMINI_ENDPOINTS ="/v1beta/models/gemini-3.5-flash-lite:generateContent";
		
	
	protected RestClient restclient;
	
	@BeforeTest
	public void Setup() {
		
		restclient = new RestClient();
		
	}
	
	@BeforeSuite
	public void initSetup() {
		
		RestAssured.filters(new AllureRestAssured());
		BASE_URL_GOREST=ConfigManager.get("baseurl.gorest");
		
	}
	
	
}
