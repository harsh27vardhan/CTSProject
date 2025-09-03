package scripts;

import org.testng.Assert;
import org.testng.annotations.Test;
import genericLibraries.BaseClass;
import pom.HomePage;

/*
 * In this test case we are searching for a particular project from the search bar present in the home page.
 */

public class ProductSearch extends BaseClass {
    @Test
    public void searchTest() throws Exception {
        HomePage hp = new HomePage(driver);
        
        // 1. Open the search bar
        hp.openSearchBtn();
        
        // 2. Type the product name
        hp.searchForProduct(readProperty.getData("productName"));

        // 3. Submit the search using the new method
        hp.submitSearch();

        // 4. Assertion: Verify the search results page is loaded
        String searchUrl = driver.getCurrentUrl();
        Assert.assertTrue(searchUrl.contains("q=" + readProperty.getData("productName")), "Search results page did not load.");
    }
}