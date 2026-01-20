package base;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.qameta.allure.Attachment;

public class ControlAction {
	
		protected static WebDriver driver;
		protected static WebDriverWait wait;
		
		public static void start(){
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--disable-notifications");
			driver = new ChromeDriver(options);
			driver.get("https://staging.app.hirecorrecto.com/");
			driver.manage().window().maximize();
			wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		}
		
		public static void closeBrowser() {
			driver.quit();
		}
		
		
		public static void takeScreenshot(String fileName) {
			TakesScreenshot ts = (TakesScreenshot)driver;
			File scrFile = ts.getScreenshotAs(OutputType.FILE);
			try {
			FileUtils.copyFile(scrFile,new File("//.src/test/resources/screenshots" +fileName+ ".png"));
			}
			catch(IOException e) {
				e.printStackTrace();
			}
		}	
			@Attachment(value="{0}",type="image/png", fileExtension="png")
			public static byte[] takeScreenshotAndAttachedToAllure(String fileName) {
				TakesScreenshot ts = (TakesScreenshot)driver;
				return(((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES));
		}
	}
