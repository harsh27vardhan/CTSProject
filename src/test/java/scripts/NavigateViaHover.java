package scripts;

import org.testng.Assert;
import org.testng.annotations.Test;
import genericLibraries.BaseClass;
import pom.HomePage;

/*
 * In this test case we are navigate to the Mens page via hovering to the Men section button and then clicking it to visit that page.
 */

public class NavigateViaHover extends BaseClass {
    @Test
    public void navigateToFormalShirts() {
        HomePage hp = new HomePage(driver);
        hp.hoverMen(driver, utilities);
        hp.openFormalShirts();

//        Assertion: Verify the title of the Formal Shirts page
        String expectedTitle = "Men Formal Dress | Buy Best Formal Shirts For Men Online - Monte Carlo";
        System.out.println(driver.getTitle());
        Assert.assertTrue(driver.getTitle().contains(expectedTitle), "Not on the Formal Shirts page.");
    }
}