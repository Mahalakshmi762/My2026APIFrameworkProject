package com.qa.api.Utils;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.qa.api.exceptions.FrameworkException;

import io.restassured.response.Response;

public class ObjectMapperUtil {
	
	private static ObjectMapper objectMapper = new ObjectMapper();

    public static <T> T deserialize(Response response, Class<T> targetClass) {

        try {
            return objectMapper.readValue(response.getBody().asString(), targetClass);
        }
        catch (Exception e) {
            throw new FrameworkException("deserialization is failed..." + targetClass.getName());
        }

    }

}
