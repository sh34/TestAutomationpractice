package TestCases;

import Config.ConfigManager;
import DriverManeger.DriverFactory;
import DriverManeger.WebDriverManeger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseTest {

	@BeforeMethod
	@Parameters("browser")
	public void setup(String browser) {

	    try {

	        System.out.println(
	            "Launching Browser : "
	            + browser);

	        WebDriverManeger.setDriver(
	            DriverFactory.createDriver(browser));

	        WebDriverManeger.getDriver()
	            .get(ConfigManager.getBaseUrl());

	    } catch(Exception e) {

	        throw new RuntimeException(
	            "Failed to launch browser : "
	            + browser, e);
	    }
	}

    @AfterMethod
    public void tearDown() {

        WebDriverManeger.quitDriver();
    }
}