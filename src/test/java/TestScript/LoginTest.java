package TestScript;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.ControlAction;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Issue;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.TmsLink;
import pages.DashboardPage;
import pages.LoginPage;

@Epic("Ai Interview platform login")
@Feature("Login to application")
@Story("With valid values user should be able to login")
public class LoginTest extends TestBase {
	
	//we never used driver on  @test only object creation and assert verification 
	
	
	@Test
    @Description("This test attempts to log into the website using a login and a password. Fails if any error happens.\n\nNote that this test does not test 2-Factor Authentication.")
    @Severity(SeverityLevel.CRITICAL)
    @Owner("Dhanashri")
    @Issue("AUTH-123")
    @TmsLink("TMS-456")
	public void loginTest()  {
		System.out.println("Step- Launch browser and navigate to staging url");
		ControlAction.start();
		
		System.out.println("Verify- Login page is visible ");
		LoginPage loginPage = new LoginPage();
		boolean isWelcomeMsgFlag = loginPage.isWelcomeMessageDisplayed();
		Assert.assertTrue(isWelcomeMsgFlag);
		
		System.out.println("Step- Enter useremail and password and click on login button");
		loginPage.doLogin("sep25.technocredits@gmail.com", "Pass@123");
		
		System.out.println("Verify- dashboard page should be displayed");
		DashboardPage dashboardPage = new DashboardPage();
		boolean dashboardFilerFlag = dashboardPage.isDashboardFilterDisplayed();
		Assert.assertTrue(dashboardFilerFlag);

		ControlAction.takeScreenshotAndAttachedToAllure("DashBoard");
		
		
//		String expectedmsg = "By logging in, you agree to Hire360’s\r\n"
//				+ "  Terms of Use  \r\n"
//				+ "and\r\n"
//				+ "  Privacy Policy";
//		String termmsg = loginPage.getTermsOfUseMessage();
//		Assert.assertEquals(termmsg, expectedmsg);
	}	
	}
