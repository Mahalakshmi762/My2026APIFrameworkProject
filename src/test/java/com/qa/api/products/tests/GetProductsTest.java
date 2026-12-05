package com.qa.api.products.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.api.Constants.AuthType;
import com.qa.api.base.BaseTest;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GetProductsTest extends BaseTest {
	
	@Test
	public void getAllProductsTest() {
		
		Response response = restclient.get(BASE_URL_FAKE_PRODUCTS, FAKE_PRODUCTS_ENDPOINTS, null, null, AuthType.NO_AUTH,ContentType.JSON);
		
		Assert.assertEquals(response.statusCode(), 200);
	}

}
