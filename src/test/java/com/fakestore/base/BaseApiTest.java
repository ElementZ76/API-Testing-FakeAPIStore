package com.fakestore.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.BeforeClass;

import io.restassured.RestAssured;

public class BaseApiTest {
	public static Properties prop;
	//initializing logging 
    public static Logger log = LogManager.getLogger(BaseApiTest.class);
	public BaseApiTest() {
		try {
			prop = new Properties();
			String path = System.getProperty("user.dir") + "/src/test/resources/config.properties";
			FileInputStream ip = new FileInputStream(path);
            prop.load(ip);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	@BeforeClass
	public void setup() {
		// initialize properties if constructor wasnt called implicitly 
		if(prop==null) {
			new BaseApiTest();
		}
		// get the url from config file
		String apiUrl = prop.getProperty("baseurl");
		if(apiUrl==null) {
			throw new RuntimeException( "baseurl not specified in config.properties file");
		}
		// setting base url
		RestAssured.baseURI=apiUrl;
		log.info("--------------------------------------------------");
        log.info("Initializing Test Environment");
        log.info("API Base URL set to: " + apiUrl);
        log.info("--------------------------------------------------");
	}
}


