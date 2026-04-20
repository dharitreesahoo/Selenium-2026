package bsse;

import org.openqa.selenium.By;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import utils.ConfigReader;
import utils.ScreenshotUtils;
import utils.WaitUtils;

public class BaseTest extends BaseClass {

	@BeforeMethod
	@Parameters("browser")
	public void start(String browser) {

		ConfigReader.init();

		// 🔥 browser now comes from testng.xml
		setup(browser);

		getDriver().get(ConfigReader.get("url"));

		WaitUtils.waitForElement(getDriver(), By.name("username"));
	}

	@AfterMethod
	public void end(ITestResult result) {

		if (ITestResult.FAILURE == result.getStatus()) {
			ScreenshotUtils.capture(getDriver(), result.getName());
		}

		System.out.println("Ending test: " + result.getName());

		tearDown();
	}
}