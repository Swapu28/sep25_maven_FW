package TestScript;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import base.ControlAction;

public class TestBase {
		
	@BeforeMethod
	public void setup() {
		System.out.println("Step- Launch browser and navigate to url");
		ControlAction.start();
	}
	
	@AfterMethod
	public void tearDown(ITestResult result) {
		if(result.getStatus()== ITestResult.FAILURE) {
			ControlAction.takeScreenshot(result.getName());
		}
		
		System.out.println("Step- closed Browser");
		ControlAction.closeBrowser();
		
	}
	
}
