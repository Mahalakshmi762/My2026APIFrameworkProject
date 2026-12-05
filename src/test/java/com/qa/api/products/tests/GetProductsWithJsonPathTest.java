package com.qa.api.products.tests;

import java.util.List;
import java.util.Map;

import org.testng.annotations.Test;

import com.qa.api.Constants.AuthType;
import com.qa.api.Utils.JsonPathValidatorUtil;
import com.qa.api.base.BaseTest;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GetProductsWithJsonPathTest extends BaseTest{
	
	@Test
	public void getAllProducts() {
		
		Response response =
		restclient.get(BASE_URL_FAKE_PRODUCTS, FAKE_PRODUCTS_ENDPOINTS, null, null,AuthType.NO_AUTH,ContentType.ANY);
		
		List<Number> priceList = JsonPathValidatorUtil.readList(response,"$[?(@.price >50)].price");
		System.out.println(priceList);
		
		
		List<Number> idsList = JsonPathValidatorUtil.readList(response,"$[?(@.price >50)].id");
		System.out.println(idsList);
		
		List<Number> rateList = JsonPathValidatorUtil.readList(response,"$[?(@.price >50)].rating.rate");
		System.out.println(rateList);
		
		List<Map<String,Object>> idTitleList =JsonPathValidatorUtil.readList(response,"$[*].['id','title']");
		System.out.println(idTitleList);
		
		List<Map<String,Object>> idTitleCatList =JsonPathValidatorUtil.readList(response,"$[*].['id','title','category']");
		System.out.println(idTitleCatList);
		
		List<Number> jewlIdList =JsonPathValidatorUtil.readList(response,"$[?(@.category === 'jewelery')].id");
		System.out.println(jewlIdList);
		
		Double minprice =JsonPathValidatorUtil.read(response,"min($[*].price)");
		System.out.println(minprice);
		
		
		
	}

}
