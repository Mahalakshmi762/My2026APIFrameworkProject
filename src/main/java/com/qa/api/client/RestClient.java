package com.qa.api.client;

import static io.restassured.RestAssured.expect;

import java.io.File;
import java.util.Base64;
import java.util.Map;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.api.Constants.AuthType;
import com.qa.api.Manager.ConfigManager;
import com.qa.api.exceptions.FrameworkException;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static org.hamcrest.Matchers.*;


public class RestClient {
	
	
	//define Response spec
	private ResponseSpecification responseSpec200 = expect().statusCode(200);
	private ResponseSpecification responseSpec200or201 = expect().statusCode(anyOf(equalTo(200),equalTo(201)));
	private ResponseSpecification responseSpec204 = expect().statusCode(204);
	private ResponseSpecification responseSpec200or404 = expect().statusCode(anyOf(equalTo(200),equalTo(404)));
	
	
	private RequestSpecification setupRequest(String baseurl,AuthType authType,ContentType contentType) {
		
		RequestSpecification request = RestAssured.given().log().all()
			           .baseUri(baseurl)
			           .contentType(contentType)
			           .accept(contentType);
		
		switch(authType) {
		case API_KEY:
			request.header("X-goog-api-key",ConfigManager.get("api_key"));
			break;
		case BASIC_AUTH:
			request.header("Authorization","Basic "+generateBasicAuthToken());
			break;
		case BEARER_TOKEN:
			request.header("Authorization","Bearer "+ConfigManager.get("BearerToken"));
			break;
		case NO_AUTH:
			System.out.println("Auth is not required");
			break;
		default:
			System.out.println("this Auth type is not supported ...please pass the right auth type");
			throw new FrameworkException("============INVALID AUTHTYPE=============");
			
		}

       return request;
	}
	
	private String generateBasicAuthToken() {
		
		//admin:admin ==> YWRtaW46YWRtaW4=
		String Credentials = ConfigManager.get("basicauthUsername").trim()+":"+ConfigManager.get("basicauthPassword");
		return Base64.getEncoder().encodeToString(Credentials.getBytes());
	}
	
	private void applyParams(RequestSpecification request, Map<String, String> queryparams,
			Map<String, String> pathparams) {
		// TODO Auto-generated method stub
		
		if(queryparams!=null) {
			request.queryParams(queryparams);
		}
		
		if(pathparams!=null) {
			request.pathParams(pathparams);
		}
	}

	/**
	 * This method is used to call GET API's
	 * @param baseurl
	 * @param endpoint
	 * @param Queryparams
	 * @param Pathparams
	 * @param authType
	 * @param contentType
	 * @return - it returns the GET API call response
	 */
	
	public Response get(String baseurl,String endpoint,Map<String,String>Queryparams,Map<String,String>Pathparams,AuthType authType,ContentType contentType)
	{
		
		RequestSpecification request = setupRequest(baseurl,authType,contentType);
		applyParams(request,Queryparams,Pathparams);
		
		Response response = request.urlEncodingEnabled(false).get(endpoint).then().spec(responseSpec200or404).extract().response();
		response.prettyPrint();
		
		return response;
	}
	
	/**
	 * this method is used to create a resource using post call method - accepts any type of request body
	 * except the file type
	 * @param baseurl
	 * @param endpoint
	 * @param file
	 * @param Queryparams
	 * @param Pathparams
	 * @param authType
	 * @param contentType
	 * @return
	 */
	public <T> Response Post(String baseurl,String endpoint,T body ,Map<String,String>Queryparams,Map<String,String>Pathparams,AuthType authType,ContentType contentType)
	{
		
		RequestSpecification request = setupRequest(baseurl,authType,contentType);
		applyParams(request,Queryparams,Pathparams);
		
		ChainTestListener.log("Full API url is :"+baseurl+endpoint);
		ChainTestListener.log("Auth Type :" +authType);
		
		
		Response response = request.urlEncodingEnabled(false).body(body).post(endpoint).then().spec(responseSpec200or201).extract().response();
		response.prettyPrint();
		
		return response;
	}
	
	/**
	 * this method is used to create a resource using post call method - accepts the file type body
	 * @param baseurl
	 * @param endpoint
	 * @param file
	 * @param Queryparams
	 * @param Pathparams
	 * @param authType
	 * @param contentType
	 * @return
	 */
	public Response Post(String baseurl,String endpoint,File file ,Map<String,String>Queryparams,Map<String,String>Pathparams,AuthType authType,ContentType contentType)
	{
		
		RequestSpecification request = setupRequest(baseurl,authType,contentType);
		applyParams(request,Queryparams,Pathparams);
		
		Response response = request.urlEncodingEnabled(false).body(file).post(endpoint).then().spec(responseSpec200or201).extract().response();
		response.prettyPrint();
		
		return response;
	}
	
	/**
	 * this method is used to access token for OAuth2.0 based api's
	 * @param baseurl
	 * @param endpoint
	 * @param ClientId
	 * @param Clientsecret
	 * @param granttype
	 * @param contentType
	 * @return - this will return a response with access token 
	 */
	
	public Response Post(String baseurl,String endpoint,String ClientId,String Clientsecret,String granttype,ContentType contentType)
	{
		
		Response response = RestAssured.given()
		            .contentType(contentType)
		            .formParam("grant_type",granttype)
		            .formParam("Client_Id", ClientId)
		            .formParam("Client_secret", Clientsecret)
		           .when().urlEncodingEnabled(false)
		            .post(baseurl+endpoint);
		
		response.prettyPrint();
		return response;
		           
	}
	
	
	
	public <T> Response Put(String baseurl,String endpoint,T body ,Map<String,String>Queryparams,Map<String,String>Pathparams,AuthType authType,ContentType contentType)
	{
		
		RequestSpecification request = setupRequest(baseurl,authType,contentType);
		applyParams(request,Queryparams,Pathparams);
		
		Response response = request.urlEncodingEnabled(false).body(body).put(endpoint).then().spec(responseSpec200or201).extract().response();
		response.prettyPrint();
		
		return response;
	}

	public <T> Response Patch(String baseurl,String endpoint,T body ,Map<String,String>Queryparams,Map<String,String>Pathparams,AuthType authType,ContentType contentType)
	{
		
		RequestSpecification request = setupRequest(baseurl,authType,contentType);
		applyParams(request,Queryparams,Pathparams);
		
		Response response = request.urlEncodingEnabled(false).body(body).patch(endpoint).then().spec(responseSpec200or201).extract().response();
		response.prettyPrint();
		
		return response;
	}
	
	public <T> Response delete(String baseurl,String endpoint,AuthType authType,ContentType contentType)
	{
		
		RequestSpecification request = setupRequest(baseurl,authType,contentType);
		
		
		Response response = request.urlEncodingEnabled(false).delete(endpoint).then().spec(responseSpec204).extract().response();
		
		response.prettyPrint();
		return response;
	}

	

}
