package TestCases;


import DriverManeger.WebDriverManeger;
import Pages.LoginPage;

import org.testng.Assert;
import org.testng.annotations.Test;


public class LoginTest extends BaseTest {

   @Test
    public void verifyHomePageTitle() {

        String title =
                WebDriverManeger.getDriver().getTitle();
System.out.print(title);       Assert.assertTrue(title.contains("Test Login | Practice Test Automation"));
    }
    
   
   
   @Test
   public void verifyHomePagelogo() {

       String logo = WebDriverManeger.getDriver().getTitle();
System.out.print(logo);       Assert.assertTrue(logo.contains("Test Login | Practice Test Automation"));
   }
   
   @Test
   public void verifysucess() {
	   LoginPage page =new LoginPage();
   Assert.assertEquals(
           page.getLoggedInSuccessfullyHeader(),
           "Logged In Successfully");
   }
}