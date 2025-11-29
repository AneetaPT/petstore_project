package stepdefinition;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;

import java.io.IOException;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageobjects.DogsPage;
import pageobjects.DogsProductPage;
import pageobjects.HomePage;
import utilities.report;
import utilities.screenshots;

public class Dtc3_RemoveItemFromCart extends report{
	public HomePage home;
	public DogsPage dogspage;
	public DogsProductPage dogsproduct;
	 screenshots s=new screenshots(Hooks.driver);

	public Dtc3_RemoveItemFromCart()
	{
		this.home=new HomePage(Hooks.driver);
		this.dogspage=new DogsPage(Hooks.driver);
		this.dogsproduct=new DogsProductPage(Hooks.driver);

	}
	@Given("I am on the Dogs category page to remove items")
	public void i_am_on_the_Dogs_category_page_to_remove_items() {
		home.clickEnterTheStore();
		home.login();
		home.clickDogs();
		logger=extent.startTest("remove item from cart");
	}
	
	
	@When("I add product {string} item {string} to the cart")
	public void i_add_product_item_to_the_cart(String string, String string2) {
		dogsproduct.openProductByProductId(string);
		dogsproduct.addItemByItemId(string2);

	}

	@When("I remove item {string} from the cart")
	public void i_remove_item_from_the_cart(String string) {
		dogsproduct.removeItem(string);
	}
	
	

	@Then("the item {string} should no longer be present in the cart")
	public void the_item_should_no_longer_be_present_in_the_cart(String string) throws IOException {
		
            try {
                boolean present = dogsproduct.isItemPresent(string);
    	        assertFalse(present);
                logger.log(LogStatus.PASS, "removed "+ string+" successfully");
            } catch (AssertionError e) {
                s.takess("Dtc3_RemoveItemFromCart"+string);
       			logger.log(LogStatus.FAIL, "removed "+ string+" failed");
       			System.out.println("screenshot taken successfully");
       			throw e;
            }
	}
	
	

}
