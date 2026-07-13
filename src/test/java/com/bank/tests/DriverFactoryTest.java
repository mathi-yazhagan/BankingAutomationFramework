package com.bank.tests;
import com.bank.drivers.DriverFactory;
import com.bank.utils.ConfigReader;


public class DriverFactoryTest {

	public static void main(String[] args) {
		new ConfigReader();
		DriverFactory.getDriver();
	}
}
