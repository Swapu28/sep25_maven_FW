package testscriptsStandAlone;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Deleteque {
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
	public void deleteJob() {
		driver.findElement(By.xpath("//input[@id='outlined-adornment-email']")).sendKeys("sep25.technocredits@gmail.com");
		driver.findElement(By.xpath("//input[@id='outlined-adornment-password']")).sendKeys("Pass@123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
			
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(30));
		WebElement dashboard = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Dashboard']")));
		System.out.println(driver.findElement(By.xpath("//p[text()='Dashboard']")).getText());
		driver.findElement(By.xpath("//span[text()='Library']")).click();
		String actualQue ="Selenium question";
		String ExpectedQue = driver.findElement(By.xpath("//p[text()='Selenium question'][1]")).getText();
		Assert.assertEquals(actualQue, ExpectedQue);
		driver.findElement(By.xpath("//p[text()='Selenium question']/following-sibling::div/div/div")).click();
		//driver.findElement(By.xpath("//img[@alt='Menu'][1]")).click(); // r
		driver.findElement(By.xpath("//li[text()='Delete']")).click();
		driver.findElement(By.xpath("//button[text()='Yes']")).click();
	}	
}
