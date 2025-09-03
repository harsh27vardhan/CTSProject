package scripts;

import org.testng.Assert;
import org.testng.annotations.Test;
import genericLibraries.BaseClass;
import pom.LoginPage;

/*
 * In this test case we are logging in with the invalid credentials and verifying if the error message is displaying or not.
 */

public class InvalidLogin extends BaseClass {
    @Test
    public void invalidLoginTest() throws Exception {
        LoginPage lp = new LoginPage(driver);
        lp.clickLogin();
        lp.performLogin(readProperty.getData("invalidEmail"), readProperty.getData("invalidPassword"));
        
        // Assertion: Verifying that the error message is displayed
        Assert.assertTrue(lp.getErrorMessage().isDisplayed(), "Error message for invalid login is not visible.");
    }
}