package stepdefinition;

import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.util.List;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageobjects.HomePage;
import pageobjects.productsSelection;
import utilities.report;
import utilities.screenshots;

public class Ctc7_VerifyNames extends report{
	 private HomePage home;
	 private productsSelection cats;
	 screenshots s=new screenshots(Hooks.driver);
@Given("I am on the Cats category page")
public void i_am_on_the_Cats_category_page() {
	logger=extent.startTest("Ctc7_VerifyNames");
	home = new HomePage(Hooks.driver);
    home.clickEnterTheStore();
    home.clickCats();
}

@When("I fetch all cats product names")
public void i_fetch_all_cats_product_names() {
	cats = new productsSelection(Hooks.driver);
}

@Then("the product {string} should be present in cats")
public void the_product_should_be_present_in_cats(String string) throws IOException {
	List<String> names = cats.getProductNames();
	System.out.println(names);
	boolean found = names.stream()
           .anyMatch(n -> n.equalsIgnoreCase(string.trim()));
	
	try {
		
   assertTrue(found, "Expected product not found: " + string);
   logger.log(LogStatus.PASS, "found product "+string);
   Allure.step("tc7 passed");
	}
	catch(AssertionError e)
	{
		s.takess("Ctc7_VerifyNames_"+string);
		logger.log(LogStatus.FAIL, string+" not found ");
		Allure.addAttachment("Screenshot take succesfully", e.getMessage());
		System.out.println("screenshot taken successfully");
		throw e;
	}
}
}
