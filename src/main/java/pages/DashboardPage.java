package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import base.ControlAction;

public class DashboardPage extends ControlAction{
	
	@FindBy(xpath="//p[text()='Dashboard Filters :']")
	WebElement dashBoardDisplay;
	
	@FindBy(xpath="//span[text()='Library']")
	WebElement libraryMenuLink;
	
	
	public DashboardPage(){
		PageFactory.initElements(driver,this);
	}
	public boolean isDashboardFilterDisplayed(){
			wait.until(ExpectedConditions.visibilityOf(dashBoardDisplay));
			boolean flag = dashBoardDisplay.isDisplayed();
			return flag;
	}	
		
	}
