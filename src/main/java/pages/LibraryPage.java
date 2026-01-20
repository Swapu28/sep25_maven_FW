package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;

import base.ControlAction;

public class LibraryPage extends ControlAction {

	@FindBy(xpath="//div[@class='MuiBox-root css-1up2tk8'][1]//p[text()='Try Question'][1]")
	WebElement tryQuestionOptionforFirstQuestionElement;
	
	@FindBy(xpath= "//button[contains(text(), 'Draft')]")
	WebElement draftTabElement;
	
	@FindBy(xpath="//p[text()='Add Question']")
	WebElement addQuestionBtnElement;
	
	@FindBy(xpath="//ul[@role='manu'/li")
	List<WebElement> listofAddQuestionOptionsElement; //verification for options we find list
	
	@FindBy(xpath="//li[@role='menuitem'][text()='MCQ']")
	WebElement mcqOptionListElement;
	
	@FindBy(xpath = "//input[@placeholder='Search Question']")
	WebElement searchQuestionInputElement;
	
	@FindBy(xpath = "//div[@class='MuiStack-root css-1j9lmdf']")
	List<WebElement> questionListElement; 
	
	public LibraryPage() {
		PageFactory.initElements(driver,this);    //pageFcatory initiation .
	}
	
	public void waitforPageLoad() {
		wait.until(ExpectedConditions.visibilityOf(tryQuestionOptionforFirstQuestionElement));
	}
	public void clickonDraftTab() {
		draftTabElement.click();
	}
	
	public void clickOnAddQuestionBtn() {
		addQuestionBtnElement.click();
	}
	
	public List<String> getAddQuestionOptions(){
		wait.until(ExpectedConditions.visibilityOfAllElements(listofAddQuestionOptionsElement));
		List<String> listOfOption =new ArrayList<String>();
		for(WebElement e :listofAddQuestionOptionsElement) {
			listOfOption.add(e.getText());
		}
		return listOfOption;
	}
	
	public void clickOnMCQOption() {
		wait.until(ExpectedConditions.visibilityOf(mcqOptionListElement));
		mcqOptionListElement.click();
	}
	
	public void searchQuestionByTitle(String questionTitle) {
		wait.until(ExpectedConditions.visibilityOf(searchQuestionInputElement));
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[name()='svg'][@fill='currentColor'])[2]"))).click();
		}
		catch(Exception e) {

		}
		searchQuestionInputElement.sendKeys(questionTitle);	
	}
	
	public boolean isQuestionDisplayedIntheDraftByTitle(String questionTitle){
		String locator = "//div[@class='MuiStack-root css-1j9lmdf']//p[text()='"+questionTitle+"']";
		try{
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locator)));
			return true;
		}catch(Exception e){
			return false;
		}
	}
	
	public int getNumberOfQuestionsIntheList(){
		wait.until(ExpectedConditions.visibilityOfAllElements(questionListElement));
		return questionListElement.size();
	}
	
	public List<String> getListOfQuestionTitle(){
		List<String> questionTitleList = new ArrayList<String>();
		int totalQ = getNumberOfQuestionsIntheList();
		for(int count=1;count<=totalQ;count++){
			String locator = "((//div[@class='MuiStack-root css-1j9lmdf'])["+count+"]//p)[2]";
			String title  = driver.findElement(By.xpath(locator)).getText();
			questionTitleList.add(title);
		}
		return questionTitleList;
	}
}

