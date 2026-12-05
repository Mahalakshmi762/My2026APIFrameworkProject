package com.qa.geminiapi.tests;

import org.testng.annotations.Test;

import com.qa.api.Constants.AuthType;
import com.qa.api.Manager.ConfigManager;
import com.qa.api.base.BaseTest;

import io.restassured.http.ContentType;

public class GoogleGeminiPromptTest  extends BaseTest{
	
	@Test
	public void geminipromptTest() {
		
		String requestbody ="{\r\n"
				+ "    \"contents\": [\r\n"
				+ "        {\r\n"
				+ "            \"parts\": [\r\n"
				+ "                {\r\n"
				+ "                    \"text\": \"Explain how AI works in a few words\"\r\n"
				+ "                }\r\n"
				+ "            ]\r\n"
				+ "        }\r\n"
				+ "    ]\r\n"
				+ "}";
		
		ConfigManager.set("api_key","{apikey}");
		
		restclient.Post(BASE_URL_GEMINI, GEMINI_ENDPOINTS,requestbody,null,null,AuthType.API_KEY,ContentType.JSON);
		
	}

}
