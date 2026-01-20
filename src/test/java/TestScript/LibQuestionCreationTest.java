package TestScript;

import java.io.IOException;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pages.CreateQuestionPage;
import pages.LibraryPage;
import utility.ExcelOperation;
import utility.TimeDateUtility;

public class LibQuestionCreationTest extends TestBase {
	
	@Test
	public void createDraftQuestion(){
		
		System.out.println("STEP-1: Click on Library Menu to navigate from Dashboard page to Library page.");
		dashboardPage.navigateToLibrary();
		//dashboard.navigateToMenu(menu);
		
		LibraryPage libraryPage = new LibraryPage();
		libraryPage.waitforPageLoad();
		
		System.out.println("STEP-2: Click on Draft to navigate to Draft Tab.");
		libraryPage.clickonDraftTab();
		
		System.out.println("STEP-3: Click on Add Question button to display Menu Options.");
		libraryPage.clickOnAddQuestionBtn();
		
		System.out.println("VERIFY - MCQ and Programing option is visible");
		List<String> addQuestionOptionsList = libraryPage.getAddQuestionOptions();
		Assert.assertEquals(addQuestionOptionsList.size(), 2);
		Assert.assertEquals(addQuestionOptionsList.get(0), "MCQ");
		Assert.assertEquals(addQuestionOptionsList.get(1), "Programming");
		
		System.out.println("STEP-4: Click on MCQ Menu Item to display the Create Question page.");
		libraryPage.clickOnMCQOption();
		
		System.out.println("VERIFY - Create Question drawer is visible");
		CreateQuestionPage createQuestionPage = new CreateQuestionPage();
		createQuestionPage.waitforPageLoad();
		boolean createQuestionTitleFlag = createQuestionPage.isCreateQuestionTitleDisplayed();
		Assert.assertTrue(createQuestionTitleFlag);
		
		System.out.println("STEP-5: Provide Test data for Problem Title field.");
		String title = "String Immutability" + "_" + TimeDataUtility.getTimeStamp();
		createQuestionPage.setQuestionTitle(title);
		
		
		System.out.println("STEP-6: Provide Test data for Problem Statement field.");
		createQuestionPage.setQuestionProblemStatement("Is String Immutable ?");
		
		System.out.println("STEP-7: Provide Test data for Maximum Score field.");
		createQuestionPage.setScore(2);
		
		
		System.out.println("STEP-8: Provide Test data & click to select Difficulty field.");
		createQuestionPage.setQuestionDifficulty("Easy");
		
		System.out.println("STEP-9: Provide Test data for Option 1 field.");
		createQuestionPage.setOption(1,"Yes");
		
		System.out.println("STEP-10: Provide Test data for Option 2 field.");
		createQuestionPage.setOption(2,"No");
		
		
		System.out.println("STEP-11: If value is available, Add & provide Test data for Option 3 field.");
		createQuestionPage.addOption(3);
		createQuestionPage.setOption(3, "May be");
		
		System.out.println("STEP-12: If value is available, Add & provide Test data for Option 4 field.");
		createQuestionPage.addOption(4);
		createQuestionPage.setOption(4, "Can't say");
		
		System.out.println("STEP-13: Choose correct answer Option from provided Option values.");
		createQuestionPage.setCorrectOption(1);
		
		System.out.println("STEP-14: Provide Test data for Labels field.");
		createQuestionPage.setLabel("String");
		
		System.out.println("STEP-15: Search & select value to provide Test data for Skills field.");
		createQuestionPage.setSkill("core java");
		
		System.out.println("STEP-16: Search & select value to provide Test data for Topics field.");
		createQuestionPage.setSkillTopic("string");
		
		System.out.println("STEP-17: Click on Save as Draft button to save the Question as Draft.");
		createQuestionPage.clickOnActionBtn("Save as Draft");
		boolean successMessageFlag = createQuestionPage.isSnackBarDisplayed();
		Assert.assertTrue(successMessageFlag, "Question Save successfully message was not displayed");
		
		System.out.println("STEP-18: Use Search to find created Draft Question using Problem Title.");
		libraryPage.searchQuestionByTitle(title);
		
		System.out.println("STEP-19: Verify Actual Problem Title with Expected Problem Title to Validate Draft Question Creation.");
		boolean questionVisibleFlag = libraryPage.isQuestionDisplayedIntheDraftByTitle(title);
		Assert.assertTrue(questionVisibleFlag, "Searched Question not found. Test Failed.");
		
		System.out.println("STEP-18: Use Search to find created Draft Question using Problem Title.");
		libraryPage.searchQuestionByTitle(title);
		
		System.out.println("STEP-19: Verify Actual Problem Title with Expected Problem Title to Validate Draft Question Creation.");
		questionVisibleFlag = libraryPage.isQuestionDisplayedIntheDraftByTitle(title);
		Assert.assertTrue(questionVisibleFlag, "Searched Question not found. Test Failed.");
		
	}
	
	@DataProvider
	public Object[][] getQuestionDataProvider() throws IOException{
		Object[][] questionData = ExcelOperation.getData(".//src/main/java/utility/ExcelOperation.java", "Questions");
		return questionData;
		
	}
	
}
