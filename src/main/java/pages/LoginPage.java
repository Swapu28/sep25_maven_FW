package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.ControlAction;
import io.qameta.allure.Step;

public class LoginPage extends ControlAction{
		@FindBy(xpath="//span[text()='Welcome to HireCorrecto']")
		WebElement welcomeToHCElement;
		
		@FindBy(xpath="//input[@id='outlined-adornment-email']")
		WebElement emailInputElement;
		
		@FindBy(xpath="//input[@id='outlined-adornment-password']")
		WebElement passwordInputElement;
		
		@FindBy(xpath="//button[@type='submit']")
		WebElement loginbtnElement;
		
		@FindBy(xpath="//img[@class='MuiBox-root css-8atqhb']")
		WebElement imageOfLoginpageElement;
		
		@FindBy(xpath="//span[@class='MuiTypography-root MuiTypography-p jss8 css-1cp7erd']")
		WebElement termsAndPolicyMsg;
		
		public LoginPage() {
			PageFactory.initElements(driver, this); //constructor for page factory
		}
		
		@Step("verify the welcome page msg")
		public boolean isWelcomeMessageDisplayed(){
			boolean flag = welcomeToHCElement.isDisplayed();
			return flag;
		}
		
		@Step("verify the img is displayed")
		public boolean isLoginPageInitialImageIsDisplayed(){
			boolean imageFlag =imageOfLoginpageElement.isDisplayed();
			return imageFlag;
		}
		
		@Step("verify the text msg")
		public String getTermsOfUseMessage(){
			String text = termsAndPolicyMsg.getText();
			return text;
		}
		
		@Step("Login with user name {0} and password as {1}")
		public void doLogin(String username, String password) {
			emailInputElement.sendKeys(username);
			passwordInputElement.sendKeys(password);
			loginbtnElement.click();
		}
	}
	
