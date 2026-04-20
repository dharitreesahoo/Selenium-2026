package tests;

import org.testng.annotations.Test;

import bsse.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

	@Test
	public void validLoginTest() {

		// 🔥 use getDriver() instead of driver
		LoginPage loginPage = new LoginPage(getDriver());

		loginPage.enterUsername("Admin");
		loginPage.enterPassword("admin123");
		loginPage.clickLogin();
	}
}