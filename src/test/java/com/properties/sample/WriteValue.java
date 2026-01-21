package com.properties.sample;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.Properties;

public class WriteValue {
	
	public static void main(String[] args) throws FileNotFoundException {
		File file=new File("D:\\SampleTaskLatest\\Properties\\src\\test\\resources\\prop\\config1.properties");
		FileOutputStream ot=new FileOutputStream(file);
		
		Properties prop=new Properties();
		prop.setProperty("userName", "Vasanthakumar");
		prop.setProperty("passWord", "Vasanth143@");
		prop.setProperty("Url", "https://demo.nopcommerce.com/login?returnUrl=%2F");
		
		prop.save(ot, "Sucess Message");
		System.out.println("Successfull");
		
	}

}
