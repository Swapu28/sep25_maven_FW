package TestScript;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;


public class DrangAndDrop{
	
		public void dragAndDropTest() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Static.html");
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		Actions action =new Actions(driver,Duration.ofSeconds(10));
	
		WebElement interaction = driver.findElement(By.xpath("//a[contains(text(),'Interactions ')]"));
		action.moveToElement(interaction).perform();
		WebElement draganddrop = driver.findElement(By.xpath("//a[contains(text(),'Drag and Drop ')]"));
		action.moveToElement(draganddrop).perform();
		//action.build().perform();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(),'Static')]"))).click();
		System.out.println("select static option");
		System.out.println("--------------------------------------------");
		WebElement imageS = driver.findElement(By.xpath("//img[@id='angular']"));
		WebElement area = driver.findElement(By.xpath("//div[@id='droparea']"));
		
		action.dragAndDrop(imageS,area).perform();
		}
		@Test
		public void doubleClick() {
			WebDriver driver = new ChromeDriver();
			driver.get("http://automationbykrishna.com/#");
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			Actions action =new Actions(driver,Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(),'Basic Elements')]")));

			WebElement linkclick = driver.findElement(By.xpath("//a[contains(text(),'Double-click on me')]"));
			JavascriptExecutor je =(JavascriptExecutor) driver;
			je.executeScript("arguments[0].scrollIntoView(true)", linkclick);
			action.doubleClick(linkclick);
			
			//String expected="You successfully double clicked it";
			Alert alert = driver.switchTo().alert();
			String Actual=alert.getText();
			Assert.assertEquals(Actual,"You successfully double clicked it");
			System.out.println(Actual);
			alert.accept();		
		}
		
	public static void main(String[] args) {
		DrangAndDrop drang1 = new DrangAndDrop();
		drang1.dragAndDropTest();
		
		DrangAndDrop doubleclick =new DrangAndDrop();
		doubleclick.doubleClick();
		
	}

}