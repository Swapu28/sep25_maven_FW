package testscriptsStandAlone;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AssessmentCreate {
	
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
			driver.findElement(By.xpath("//input[@id='outlined-adornment-email']")).sendKeys("sep25.technocredits@gmail.com");
			driver.findElement(By.xpath("//input[@id='outlined-adornment-password']")).sendKeys("Pass@123");
			
			driver.findElement(By.xpath("//button[@type='submit']")).click();
			WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(30));
			WebElement dashboard = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Dashboard']")));
			System.out.println(driver.findElement(By.xpath("//p[text()='Dashboard']")).getText());
		}
		
	@Test
	public void assessmentCreate () throws InterruptedException {
		driver.findElement(By.xpath("//a[@href='/job_openings']/div[@role='button']")).click();
		driver.findElement(By.xpath("//div[@class='MuiStack-root css-2p02bx']")).click();
		driver.findElement(By.xpath("//button[text()='Assessments']")).click();
		driver.findElement(By.xpath("//p[text()='Create Assessment']")).click();
		driver.findElement(By.xpath("//li[@role='menuitem'][text()='Create Assessment']")).click();
		driver.findElement(By.xpath("//span[text()='Public Library']")).click();
		driver.findElement(By.xpath("//span[text()='Upskilling']")).click();
		//driver.findElement(By.xpath("//input[@placeholder='Search Skills']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//p[text()='core java']")).click();
		driver.findElement(By.xpath("//p[text()='selenium']")).click();
		driver.findElement(By.xpath("//button[text()='Next']")).click();
		
		driver.findElement(By.xpath("//input[@id='Test Name-id']")).sendKeys("Test for Practice");
		
		//driver.findElement(By.xpath("//span[@class='MuiSlider-track css-10opxo5']")).sendKeys(Keys.values(left: 20%; width: 80%))	;		
		WebElement discription=driver.findElement(By.xpath("//div[@class='MuiBox-root css-79elbk']//div[@scrolling='auto']"));
		discription.sendKeys(Keys.ENTER);
		discription.sendKeys("Which keyword is used to inherit a class in java?");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@class='MuiBox-root css-i5q2k0']")).click();  //click next
		Thread.sleep(1000);
		
		/*driver.findElement(By.xpath("//p[text()='Add Skillset']")).click();
		Thread.sleep(1000);
		WebElement search=driver.findElement(By.xpath("//input[@placeholder='Search Skill']"));
		search.sendKeys("core java");
		search.sendKeys(Keys.ARROW_DOWN);
		search.sendKeys(Keys.ENTER);
		search.sendKeys(Keys.UP);
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[@aria-label='Open']")).click();
		driver.findElement(By.xpath("(//fieldset[@class='MuiOutlinedInput-notchedOutline css-igs3ac'])[3]")).sendKeys("2");		
		driver.findElement(By.xpath("(//fieldset[@class='MuiOutlinedInput-notchedOutline css-igs3ac'])[4]")).sendKeys("3");
		driver.findElement(By.xpath("(//fieldset[@class='MuiOutlinedInput-notchedOutline css-igs3ac'])[5]"))*/
		
		driver.findElement(By.xpath("//button[text()='Next']")).click();
		driver.findElement(By.xpath("//img[@alt='list']")).click();
		driver.findElement(By.xpath("(//input[@class='PrivateSwitchBase-input css-1m9pwf3'])[2]")).click();
	
	}
}

