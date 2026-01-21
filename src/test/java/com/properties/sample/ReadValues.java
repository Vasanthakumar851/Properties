package com.properties.sample;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class ReadValues {
	
	public static void main(String[] args) throws Exception {
		File file=new File("D:\\SampleTaskLatest\\Properties\\src\\test\\resources\\prop\\config1.properties");
		FileInputStream reader=new FileInputStream(file);
		
		Properties properties=new Properties();
		properties.load(reader);
		
		Object object = properties.get("Url");
		String pass = properties.getProperty("userName");
		String user = properties.getProperty("userName", "Vasanth");
		
		System.out.println("Url: "+ object);
		System.out.println("Password: "+ pass);
		System.out.println("UserName: "+ user);
		
		
		
	}
	

}
