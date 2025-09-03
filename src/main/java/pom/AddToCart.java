package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericLibraries.WebDriverUtilities;

/*
 This particular class represents the Cart page.
 Here we are locating and storing the elements which are required for the test cases from the Cart page
 Then we are creating the methods which we are going to use in the test cases.
 */

public class AddToCart {
	
	@FindBy(xpath = "//a[text()= 'MEN']")
    private WebElement menButton;
	
	@FindBy(xpath = "//img[@alt=\"Men Green Self Design V Neck Sleeveless Sweater\"]")
	private WebElement product1;
	
	@FindBy(xpath = "//*[@id=\"facet-main\"]/product-list/div/product-item[5]/div[2]/div/button[1]/span[1]")
	private WebElement quickView1;
	
	@FindBy(xpath = "//img[@alt=\"Men Maroon & Navy Blue Self Design V Neck Full Sleeve Pullover\"]")
	private WebElement product2;
	
	@FindBy(xpath = "//*[@id=\"facet-main\"]/product-list/div/product-item[6]/div[2]/div/button[1]/span[1]")
	private WebElement quickView2;
	
	@FindBy(xpath = "/html/body/div[8]/section/div/div[1]/div/div[1]/div[4]/form/product-payment-container/button/span[1]") //add to bag
	private WebElement addToCart;
	
	@FindBy(xpath = "/html/body/div[6]/cart-drawer/header/button")
	private WebElement closeSideCart;
	
	@FindBy(xpath = "//*[@id=\"shopify-section-sections--24442057392416__header\"]/store-header/div/div/div[2]/div/div/a[3]")
	private WebElement goToCart; //main cart
	
	@FindBy(xpath = "//*[@id=\"mini-cart\"]/footer/a")
	private WebElement gotoBag;
	
	 public AddToCart(WebDriver driver) {
	        PageFactory.initElements(driver, this);
	    }

	    public void clickMenCategory() {
	        menButton.click();
	    }

	    public void selectProduct1(WebDriver driver) throws InterruptedException {
	        product1.click();
//	    	util.mouseHover(driver, product1);
//	        quickView1.click();
	        addToCart.click();
	        Thread.sleep(3000);
	        closeSideCart.click();
	        Thread.sleep(1000);
	        driver.navigate().back();
	        
	    }


	   public void goToCart() throws InterruptedException {
		   goToCart.click();
		   Thread.sleep(1000);
		   gotoBag.click();
	   }

	public void selectProduct2(WebDriver driver) {
		product2.click();
//    	util.mouseHover(driver, product2);
//      quickView2.click();	
        addToCart.click();
        
        closeSideCart.click();
        driver.navigate().back();
		
	}
	
	
	
}