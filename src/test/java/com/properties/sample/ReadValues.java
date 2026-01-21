package com.properties.sample;

import java.io.File;
import java.io.FileReader;
import java.util.Properties;
import java.util.Set;

public class ReadValues {
	
	public static void main(String[] args) throws Exception {
		File file=new File("D:\\SampleTaskLatest\\Properties\\src\\test\\resources\\prop\\config.properties");
		FileReader fileReader=new FileReader(file);
		
		Properties properties=new Properties();
		properties.load(fileReader);
		
		Set<String> stringPropertyNames = properties.stringPropertyNames();
		
		Object object = properties.get("username");
		String property = properties.getProperty("pass");
		
		
		System.out.println(object);
		System.out.println(property);
		System.out.println(properties.get("url").toString());
		
	}
	

}
