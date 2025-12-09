package stepdefinition;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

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

public class Dtc4_UpdateCart extends report {
	public HomePage home;
	public productsSelection dogspage;
	public utilities dogsproduct;
	 screenshots s=new screenshots(Hooks.driver);

	public Dtc4_UpdateCart()
	{
		this.home=new HomePage(Hooks.driver);
		this.dogspage=new productsSelection(Hooks.driver);
		this.dogsproduct=new utilities(Hooks.driver);

	}

@Given("I am on the Dogs category page to update cart")
public void i_am_on_the_Dogs_category_page_to_update_cart() {
	home.clickEnterTheStore();
	home.login();
	home.clickDogs();
	logger=extent.startTest("update cart");
	
}

@When("I add the product with productId {string} and itemId {string} to the cart")
public void i_add_the_product_with_productId_and_itemId_to_the_cart(String string, String string2) {
	dogsproduct.openProductByProductId(string);
	dogsproduct.addItemByItemId(string2);
}

@When("I change the quantity of {string} to {string}")
public void i_change_the_quantity_of_to(String string, String string2) {
    dogsproduct.changeQuantity(string, string2);
}


@Then("the quantity of {string} should be {string}")
public void the_quantity_of_should_be(String string, String string2) throws IOException {
	 int qty = dogsproduct.getQuantityForItem(string);
	 
     try {
         assertEquals(String.valueOf(qty), string2);
         logger.log(LogStatus.PASS, "verified quantity"+ string);
         Allure.step("tc4 passed");
     } catch (AssertionError e) {
         System.out.println("Assertion failed for quantity check: " + e.getMessage());
         s.takess("Dtc4_UpdateCart"+string);
			logger.log(LogStatus.FAIL, string+" not found ");
			System.out.println("screenshot taken successfully");
			Allure.addAttachment("Screenshot take succesfully", e.getMessage());
			throw e;
     }
}

}
