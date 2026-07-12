package com.bank.tests;

import com.bank.utils.ConfigReader;

public class ConfigReaderTest {
		public static void main(String[] arg) {
			
			new ConfigReader();
			System.out.println(ConfigReader.getProperties("browser"));
			System.out.print(ConfigReader.getProperties("url"));
		}
}
