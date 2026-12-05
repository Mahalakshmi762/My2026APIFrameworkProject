package com.qa.api.Manager;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {
	
	//read prop from Config prop file using java 
	
	private static Properties prop = new Properties();
	
	static {
		
		//mvn clean install -Denv=qa/dev/stage/uat/prod
				//mvn clean install -Denv=qa
				//mvn clean install -- by default, tcs should be executed on QA env.

				String envName = System.getProperty("env", "qa");//qa
				System.out.println("Running test cases on env : "+ envName);
				String fileName = "config_"+envName+".properties"; //config_qa.properties
		
	            
	            InputStream input = ConfigManager.class.getClassLoader().getResourceAsStream(fileName);
	
	   if(input!=null) {
		
		  try {
			prop.load(input);
			System.out.println("Config properties is ------->"+prop);
		  } catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		 }
	  }
	

   }
      public static String get(String key) {
		
    	  String value = prop.getProperty(key);
    	    if (value == null) {
    	        throw new RuntimeException("Key not found in config.properties: " + key);
    	    }
    	    return value.trim();
		
	 	
      }
      
      public static void set(String key,String Value) {
  		
  		 prop.setProperty(key, Value);
  		
  	 	
        }
  	
}
