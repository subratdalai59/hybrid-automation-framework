package com.company.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.company.automation.config.ConfigReader;

public class ConfigReaderTest {

	@Test
	public void verifyBrowserConfiguration() {

		String browser = ConfigReader.getBrowser();

		System.out.println("Browser: " + browser);

		Assert.assertEquals(browser, "chrome", "Browser configuration is incorrect");
	}

	@Test
	public void verifyBaseUrlConfiguration() {

		String url = ConfigReader.getBaseUrl();

		System.out.println("Application URL: " + url);

		Assert.assertFalse(url.isEmpty(), "Application URL should not be empty");
	}

	@Test
	public void verifyTimeoutConfiguration() {

		int timeout = ConfigReader.getImplicitWait();

		System.out.println("Implicit Wait: " + timeout);

		Assert.assertTrue(timeout > 0, "Timeout should be greater than zero");
	}
}
