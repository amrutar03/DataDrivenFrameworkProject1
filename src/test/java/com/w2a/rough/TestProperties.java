package com.w2a.rough;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class TestProperties {

	public static void main(String[] args) throws IOException {

		// System.out.println(System.getProperty("user.dir"));
		Properties configprop = new Properties();
		FileInputStream fi = new FileInputStream(
				System.getProperty("user.dir") + "\\src\\test\\resources\\properties\\Config.properties");
		configprop.load(fi);

		Properties orprop = new Properties();
		fi = new FileInputStream(System.getProperty("user.dir") + "\\src\\test\\resources\\properties\\OR.properties");
		configprop.load(fi);

		System.out.println(configprop.getProperty("browser"));
		System.out.println(orprop.getProperty("bmlBtn"));

	}
}




