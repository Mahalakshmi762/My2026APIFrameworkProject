package com.qa.api.products.tests;

import org.testng.annotations.Test;

import com.qa.api.Constants.AuthType;
import com.qa.api.Utils.ObjectMapperUtil;
import com.qa.api.base.BaseTest;
import com.qa.api.pojo.Products;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GetProductsWithPojoDeserialization extends BaseTest {
	
	@Test
	public void getAllProducts() {
		
		Response response =
		restclient.get(BASE_URL_FAKE_PRODUCTS, FAKE_PRODUCTS_ENDPOINTS, null, null,AuthType.NO_AUTH,ContentType.ANY);
		
		Products[] Allproducts =ObjectMapperUtil.deserialize(response,Products[].class);
		
		for(Products product:Allproducts )
		{
			
			System.out.println("id is :"+product.getId());
			System.out.println("id is :"+product.getTitle());
			System.out.println("id is :"+product.getPrice());
			System.out.println("id is :"+product.getCategory());
			System.out.println("id is :"+product.getDescription());
			System.out.println("id is :"+product.getImage());
			System.out.println("id is :"+product.getRating());
			
			System.out.println("------------------------------------");
			
		}
		
		
	}

}
