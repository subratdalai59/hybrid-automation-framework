package com.company.automation.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import com.company.automation.constants.FrameworkConstants;

public final class ConfigReader {

	private static final Properties properties = new Properties();

	static {

		try (InputStream input = Thread.currentThread().getContextClassLoader()
				.getResourceAsStream(FrameworkConstants.CONFIG_FILE_PATH)) {

			if (input == null) {
				throw new IllegalStateException("Configuration file not found: " + FrameworkConstants.CONFIG_FILE_PATH);
			}

			properties.load(input);

		} catch (IOException e) {

			throw new ExceptionInInitializerError(e);
		}
	}

	private ConfigReader() {
		// Prevent object creation
	}

	public static String getProperty(String key) {

		String value = properties.getProperty(key);

		if (value == null || value.trim().isEmpty()) {

			throw new IllegalArgumentException("Missing configuration property: " + key);
		}

		return value.trim();
	}

	public static String getBrowser() {
		return getProperty("browser");
	}

	public static String getBaseUrl() {
		return getProperty("baseUrl");
	}

	public static int getImplicitWait() {
		return Integer.parseInt(getProperty("implicitWait"));
	}

	public static int getExplicitWait() {
		return Integer.parseInt(getProperty("explicitWait"));
	}

	public static boolean isHeadless() {
		return Boolean.parseBoolean(getProperty("headless"));
	}

	public static String getExecutionMode() {
		return getProperty("execution");
	}
}
