package com.bank.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
		private static Properties properties = new Properties();
		
		public ConfigReader() {
			
			try {
				FileInputStream file = new FileInputStream("src/test/resources/config/config.properties");
				
				properties.load(file);
				
				file.close();
				
			}catch(FileNotFoundException e){
				e.printStackTrace();
			}
			
			catch(IOException e) {
				e.printStackTrace();
			}
		}
		
		public static String getProperties(String key) {
			return properties.getProperty(key);
		}
}

