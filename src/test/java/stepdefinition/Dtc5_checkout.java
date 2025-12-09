package stepdefinition;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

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

public class Dtc5_checkout extends report{
	public HomePage home;
	public productsSelection dogspage;
	public utilities dogsproduct;
	screenshots s=new screenshots(Hooks.driver);

	public Dtc5_checkout()
	{
		this.home=new HomePage(Hooks.driver);
		this.dogspage=new productsSelection(Hooks.driver);
		this.dogsproduct=new utilities(Hooks.driver);

	}

@Given("Iam on the Dogs category page to verify checkout")
public void iam_on_the_Dogs_category_page_to_verify_checkout() {
	home.clickEnterTheStore();
	home.login();
	home.clickDogs();
	logger=extent.startTest("checkout");
}

@When("user add product {string} itemid {string} to cart to check invalid condition")
public void user_add_product_itemid_to_cart_to_check_invalid_condition(String string, String string2) 
{
	dogsproduct.openProductByProductId(string);
	dogsproduct.addItemByItemId(string2);
}

@Then("if the item {string} is out of stock user should not be able to do checkout")
public void if_the_item_is_out_of_stock_user_should_not_be_able_to_do_checkout(String string) throws IOException 
{
	boolean qty = dogsproduct.checkout(string);
	 
    try {
        assertTrue(qty,"checkout not failed");
        logger.log(LogStatus.PASS, "checkout failed successfully:"+ string);
        Allure.step("checkout failed successfully");
    } catch (AssertionError e) {
        //System.out.println("Assertion failed for checkout: " + e.getMessage());
        s.takess("Dtc5_checkout"+string);
			logger.log(LogStatus.FAIL, string+"checkout not failed ");
			System.out.println("screenshot taken successfully");
			Allure.addAttachment("Screenshot take succesfully", e.getMessage());
			throw e;
    }

}
@When("user add product {string} itemid {string} to cart to check valid condition")
public void user_add_product_itemid_to_cart_to_check_valid_condition(String string, String string2) 
{
	dogsproduct.openProductByProductId(string);
	dogsproduct.addItemByItemId(string2);
}

@Then("if the item {string} is in stock user should be able to do checkout")
public void if_the_item_is_in_stock_user_should_be_able_to_do_checkout(String string) throws IOException 
{
	boolean qty = dogsproduct.checkout(string);
	 
    try {
        assertTrue(qty);
        logger.log(LogStatus.PASS, "checkout done successfully:"+ string);
        Allure.step("checkout done successfully");
    } catch (AssertionError e) {
        System.out.println("Assertion failed for checkout: " + e.getMessage());
        s.takess("Dtc5_checkout"+string);
			logger.log(LogStatus.FAIL, string+"checkout  failed ");
			System.out.println("screenshot taken successfully");
			Allure.addAttachment("Screenshot take succesfully", e.getMessage());
        throw e;
    }
}
}

