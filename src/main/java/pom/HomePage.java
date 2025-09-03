package pom;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import genericLibraries.ReadingDataPropertyFile;
import genericLibraries.WebDriverUtilities;

/*
This particular class represents the Home page.
Here we are locating and storing the elements which are required for the test cases from the Home page
Then we are creating the methods which we are going to use in the test cases.
*/

public class HomePage {

	public WebDriverUtilities util;
	public WebDriver driver;
	public ReadingDataPropertyFile read;
	
    @FindBy(xpath = "//a[text()= 'MEN']")
    private WebElement menButton;

    @FindBy(xpath = "//a[text()= 'Formal Shirts']")
    private WebElement formalShirts;

    @FindBy(xpath = "//a[@aria-label='Search' and contains(@class,'header__icon-wrapper')]")
    private WebElement searchButton;

    @FindBy(xpath = "//*[@id=\"predictive-search-form\"]/input")
    private WebElement searchBar;
    
    @FindBy(id = "footer[contact][email]")
    private WebElement newsLettermail;

    public HomePage(WebDriver driver) {
    	 this.driver = driver;
    	 this.util = new WebDriverUtilities();
    	 this.read = new ReadingDataPropertyFile();
    	 PageFactory.initElements(driver, this);
    }
    
    public void openSearchBtn() {
        searchButton.click();
    }
    
    public void searchForProduct(String productName) {
        searchBar.sendKeys(productName);
    }
    
    public void submitSearch() {
        searchBar.sendKeys(Keys.ENTER);
    }
    
    public void hoverMen(WebDriver driver, WebDriverUtilities util) {
        util.mouseHover(driver, menButton);
    }

    public void openFormalShirts() {
        formalShirts.click();
    }
    
    public void scrollToNewslettermail() throws FileNotFoundException, IOException, InterruptedException {
    	util.scroll(driver, newsLettermail);
    	Thread.sleep(2000);
        Assert.assertTrue(newsLettermail.isDisplayed(), "Newsletter email input not visible.");
    }
    

    

}