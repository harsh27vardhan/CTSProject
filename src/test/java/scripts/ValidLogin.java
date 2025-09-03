package scripts;

import org.testng.Assert;
import org.testng.annotations.Test;
import genericLibraries.BaseClass;
import pom.LoginPage;

/*
 While running the code we are getting the warnings because
 We have the version of Chrome v139 (139.0.7258.128)
 WebDriverManager resolved and downloaded ChromeDriver v139.0.7258.68
 But Selenium does not have a matching CDP module for Chrome version 139 yet
 */
/*
 * In this test case we are logging in the user with the valid credentials and verifying if the login is successfull or not.
 */

public class ValidLogin extends BaseClass {
    @Test
    public void validLoginTest() throws Exception {
        LoginPage lp = new LoginPage(driver);
        lp.clickLogin();
        lp.performLogin(readProperty.getData("email"), readProperty.getData("password"));
        
        String expectedUrl = "https://www.montecarlo.in/account";
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl, "Login was not successful.");
    }
}