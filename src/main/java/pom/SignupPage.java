package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericLibraries.WebDriverUtilities;

/*
This particular class represents the Sign up page.
Here we are locating and storing the elements which are required for the test cases from the Sign up page
Then we are creating the methods which we are going to use in the test cases.
*/

public class SignupPage {
	
	@FindBy(xpath = "//li[@class='login']")
	private WebElement loginButton;
	
	@FindBy(xpath = "//a[text()='Sign Up']")
	private WebElement signupButton;
	
	 // First Name input field
    @FindBy(id = "customer[first_name]")
    private WebElement firstNameTextField;

    // Last Name input field
    @FindBy(id = "customer[last_name]")
    private WebElement lastNameTextField;
    
    // Date of Birth input field
    @FindBy(id = "dob")
    private WebElement dobTextField;

    // Email input field
    @FindBy(id = "customer[email]")
    private WebElement emailTextField;
    
    // Mobile Number input field
    @FindBy(id = "phone")
    private WebElement mobileTextField;

    // Gender dropdown menu
    @FindBy(id = "gender")
    private WebElement genderDropdown;

    // Password input field
    @FindBy(id = "customer[password]")
    private WebElement passwordTextField;

    // The "CREATE ACCOUNT" button
//    @FindBy(xpath = "//button[text()='Create Account']")
    @FindBy(id = "submit-button")
    private WebElement createAccountButton;

    /**
     * Constructor to initialize the elements on the Sign Up page.
     * @param driver The WebDriver instance.
     */
    public SignupPage(WebDriver driver) {
    	PageFactory.initElements(driver, this);
    }

    public void navigateToSignUpForm() {
    	loginButton.click();
        signupButton.click();
    }

    public void createNewAccount(String firstName, String lastName, String dob, String email, String mobile, String gender, String password, WebDriverUtilities util){
        firstNameTextField.sendKeys(firstName);
        lastNameTextField.sendKeys(lastName);
        dobTextField.sendKeys(dob); // This field might be a date picker, but sendKeys often works.
        emailTextField.sendKeys(email);
        mobileTextField.sendKeys(mobile);
        util.dropDown(genderDropdown, gender); // Using the utility for the dropdown
        passwordTextField.sendKeys(password);
        createAccountButton.click();
    }
}