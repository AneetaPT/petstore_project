package stepdefinition;


import io.cucumber.java.en.Given;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageobjects.productsSelection;
import pageobjects.HomePage;
import utilities.report;
import utilities.screenshots;

import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.util.List;

import com.relevantcodes.extentreports.LogStatus;


public class Dtc1_VerifyNames extends report{
	 private HomePage home;
	 private productsSelection dogs;
	 screenshots s=new screenshots(Hooks.driver);
	@Given("I am on the Dogs category page")
	public void i_am_on_the_Dogs_category_page() {
		logger=extent.startTest("Dtc1_VerifyNames");
		home = new HomePage(Hooks.driver);
        home.clickEnterTheStore();
        home.clickDogs();
	}
	
	
	@When("I fetch all dog product names")
	public void i_fetch_all_dog_product_names() {
		 dogs = new productsSelection(Hooks.driver);
	}
	
	@Then("the product {string} should be present")
	public void the_product_should_be_present(String string) throws IOException, InterruptedException {
		List<String> names = dogs.getProductNames();
		
		boolean found = names.stream()
               .anyMatch(n -> n.equalsIgnoreCase(string.trim()));
		
		try {
			Thread.sleep(2000);
       assertTrue(found, "Expected product not found: " + string);
       logger.log(LogStatus.PASS, "found product "+string);
       Allure.step("tc1 passed");
		}
		catch(AssertionError e)
		{
			s.takess("Dtc1_VerifyNames_"+string);
			logger.log(LogStatus.FAIL, string+" not found ");
			Allure.addAttachment("Screenshot take succesfully", e.getMessage());
			System.out.println("screenshot taken successfully");
			throw e;
		}
		
}
}
