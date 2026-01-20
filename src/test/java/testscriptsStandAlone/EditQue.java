package testscriptsStandAlone;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class EditQue {
	WebDriver driver; 
	
	@BeforeClass
	public void launch() {
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		driver = new ChromeDriver(options);
		driver.get("https://staging.app.hirecorrecto.com");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String title = driver.getTitle();
		System.out.println(title);
	}

@Test
public void deleteJob() throws InterruptedException {
	driver.findElement(By.xpath("//input[@id='outlined-adornment-email']")).sendKeys("sep25.technocredits@gmail.com");
	driver.findElement(By.xpath("//input[@id='outlined-adornment-password']")).sendKeys("Pass@123");
	driver.findElement(By.xpath("//button[@type='submit']")).click();
		
	WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(30));
	WebElement dashboard = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Dashboard']")));
	System.out.println(driver.findElement(By.xpath("//p[text()='Dashboard']")).getText());
	driver.findElement(By.xpath("//span[text()='Library']")).click();
	Thread.sleep(1000);
	driver.findElement(By.xpath("(//button[@role='tab'])[3]")).click();
	Thread.sleep(1000);
	
	String ExpectedQue = driver.findElement(By.xpath("(//p[text()='Selenium question'])[1]")).getText();
	String actualQue ="Selenium question";
	Assert.assertEquals(actualQue, ExpectedQue);
	driver.findElement(By.xpath("//p[text()='Selenium question']/following-sibling::div/div/div")).click();
	//driver.findElement(By.xpath("//img[@alt='Menu'][1]")).click();
	driver.findElement(By.xpath("//li[@role='menuitem']//img[@alt='Edit']")).click();
		Thread.sleep(1000);
	driver.findElement(By.xpath("//input[@id='questionTitle']")).sendKeys(" Edited");
	
	WebElement maxnum=driver.findElement(By.id("score"));
	maxnum.sendKeys(Keys.BACK_SPACE);
	//maxnum.sendKeys(Keys.ARROW_UP);
	maxnum.sendKeys("04");
	driver.findElement(By.xpath("//p[@class='MuiTypography-root MuiTypography-body1 css-1qdxqui'][text()='Easy']")).click();
	driver.findElement(By.xpath("(//input[@class='PrivateSwitchBase-input MuiSwitch-input css-1m9pwf3'])[1]")).click();
	Thread.sleep(1000);
	driver.findElement(By.xpath("//input[@id='option-checkbox-1']")).click();
	driver.findElement(By.xpath("//input[@id='option-checkbox-2']")).click();
	Thread.sleep(10);
	driver.findElement(By.xpath("(//img[@class='MuiBox-root css-1t9pz9x'])[4]")).click();
	driver.findElement(By.xpath("//input[@placeholder='Type a label and press Enter']")).sendKeys("Selenium Question Edited");
	driver.findElement(By.xpath("//button[text()='Publish Changes']")).click();
	//driver.findElement(By.xpath("//button[text()='Cancel']")).click();
}
}
