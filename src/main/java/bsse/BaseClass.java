package bsse;

import org.openqa.selenium.WebDriver;

import driver.DriverFactory;

public class BaseClass {

	private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

	// setup driver per thread
	public void setup(String browser) {
		tlDriver.set(DriverFactory.createDriver(browser));
	}

	// getter for driver
	public WebDriver getDriver() {
		return tlDriver.get();
	}

	// teardown
	public void tearDown() {
		if (tlDriver.get() != null) {
			tlDriver.get().quit();
			tlDriver.remove();
		}
	}
}