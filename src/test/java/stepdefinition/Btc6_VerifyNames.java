package stepdefinition;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageobjects.productsSelection;
import pageobjects.utilities;
import pageobjects.HomePage;
import utilities.report;
import utilities.screenshots;

public class Btc6_VerifyNames extends report{
	public HomePage home;
	public productsSelection birds;
	public utilities dogsproduct;
	 screenshots s=new screenshots(Hooks.driver);

@Given("I am on the Birds category page")
public void i_am_on_the_Birds_category_page() {
	logger=extent.startTest("Btc6_VerifyNames");
	home = new HomePage(Hooks.driver);
    home.clickEnterTheStore();
    home.clickBirds();
}
@When("I fetch all birds product names")
public void i_fetch_all_birds_product_names() {
	birds = new productsSelection(Hooks.driver);
}

@Then("the product {string} should be present in birds page")
public void the_product_should_be_present_in_birds_page(String string) throws IOException {
	List<String> names = birds.getProductNames();
	System.out.println(names);
	boolean found = names.stream()
           .anyMatch(n -> n.equalsIgnoreCase(string.trim()));
	
	try {
		
   assertTrue(found, "Expected product not found: " + string);
   logger.log(LogStatus.PASS, "found product "+string);
   Allure.step("tc6 passed");
	}
	catch(AssertionError e)
	{
		s.takess("Btc6_VerifyNames_"+string);
		logger.log(LogStatus.FAIL, string+" not found ");
		Allure.addAttachment("Screenshot take succesfully", e.getMessage());
		System.out.println("screenshot taken successfully");
		throw e;
	}
}
}
