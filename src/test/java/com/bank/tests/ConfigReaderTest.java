package com.bank.tests;

import com.bank.utils.ConfigReader;

public class ConfigReaderTest {
		public static void main(String[] arg) {
			
			new ConfigReader();
			System.out.println(ConfigReader.getProperty("browser"));
			System.out.print(ConfigReader.getProperty("url"));
		}
}
