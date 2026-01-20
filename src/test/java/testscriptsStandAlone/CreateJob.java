package testscriptsStandAlone;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class CreateJob {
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
	public void login() throws InterruptedException {
		
				
	    driver.findElement(By.xpath("//input[@id='outlined-adornment-email']")).sendKeys("sep25.technocredits@gmail.com");
		driver.findElement(By.xpath("//input[@id='outlined-adornment-password']")).sendKeys("Pass@123");
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		//WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(30));
		//WebElement dashboard =	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Dashboard']")));
		//System.out.println(	driver.findElement(By.xpath("//p[text()='Dashboard']")).getText());
		//System.out.println(dashboard);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//span[text()='Library']")).click();
		
		driver.findElement(By.xpath("//p[text()='Add Question']")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//li[@role='menuitem'][1]")).click();
		Thread.sleep(1000);
		
		//create quetion start:-
		driver.findElement(By.xpath("//input[@id='questionTitle']")).sendKeys("Selenium question");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@scrolling='auto']")).sendKeys("Which method is used to launch a URL in Selenium ?");
		WebElement maxnum = driver.findElement(By.xpath("//input[@id='score']"));
		maxnum.sendKeys(Keys.ARROW_UP);
		driver.findElement(By.xpath("//p[@class='MuiTypography-root MuiTypography-body1 css-1qdxqui'][text()='Medium']")).click();
		driver.findElement(By.xpath("//input[@placeholder='Option 1']")).sendKeys("get()");
		driver.findElement(By.xpath("//input[@placeholder='Option 2']")).sendKeys("navigate()");
		driver.findElement(By.xpath("//input[@id='option-radio-1']")).click();
		driver.findElement(By.xpath("//button[text()='+ Add Option']")).click();
		driver.findElement(By.xpath("//button[text()='+ Add Option']")).click();
		driver.findElement(By.xpath("//input[@placeholder='Option 3']")).sendKeys("open()");
		driver.findElement(By.xpath("//input[@placeholder='Option 4']")).sendKeys("load()");
		driver.findElement(By.xpath("//input[@placeholder='Type a label and press Enter']")).sendKeys("Browser Navigate");
		driver.findElement(By.id("skills")).click();
		WebElement skill = driver.findElement(By.id("skills"));
		skill.sendKeys("selenium");
		Thread.sleep(1000);
		skill.sendKeys(Keys.ARROW_DOWN);
		skill.sendKeys(Keys.ENTER);
		
		//driver.findElement(By.id("topics")).click();
		WebElement topics = driver.findElement(By.xpath("//input[@id='topics']"));
		topics.sendKeys("automation testing");
		Thread.sleep(1000);
		topics.sendKeys(Keys.ARROW_DOWN);
		topics.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@type='button'][text()='Publish']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='Cancel']")).click();
	}
}
