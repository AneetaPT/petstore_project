package stepdefinition;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageobjects.productsSelection;
import pageobjects.utilities;
import pageobjects.HomePage;
import utilities.report;
import utilities.screenshots;

import java.io.IOException;
import java.time.Duration;

public class Dtc2_AddToCart extends report{
	public HomePage home;
	public productsSelection dogspage;
	public utilities dogsproduct;
	 screenshots s=new screenshots(Hooks.driver);

	public Dtc2_AddToCart()
	{
		this.home=new HomePage(Hooks.driver);
		this.dogspage=new productsSelection(Hooks.driver);
		this.dogsproduct=new utilities(Hooks.driver);
		

	}
	@Given("I am on the Catalog page")
	public void i_am_on_the_Catalog_page() {
		home.clickEnterTheStore();
		home.login();
		home.clickDogs();
		logger=extent.startTest("add to cart");
	    
	}
	
	@When("I open product with productId {string}")
	public void i_open_product_with_productId(String string) {
		dogsproduct.openProductByProductId(string);
	}

	@And("I add the item with itemId {string} to cart")
	public void i_add_the_item_with_itemId_to_cart(String string) {
		dogsproduct.addItemByItemId(string);
	}

	@Then("the cart should contain the item {string} with quantity is 1")
	public void the_cart_should_contain_the_item_with_quantity_is_1(String string) throws IOException {
		 String url = Hooks.driver.getCurrentUrl();
		 boolean onCart = url.contains("Cart.action");
		 try {
		        assertTrue(onCart, "After adding item expected to be on Cart page but URL=" + url);
		   
		 } catch (AssertionError e) {
		        System.out.println("Assertion failed for cart page URL check: " + e.getMessage());
		        throw e;
		    }
		 
		 boolean present = dogsproduct.isItemPresent(string);
		 System.out.println(present);
		 Hooks.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		 try {
		        assertTrue(present);
		        System.out.println("found item");
		        logger.log(LogStatus.PASS, "found item in cart "+ string);
		    } catch (AssertionError e) {
		        System.out.println("Assertion failed for item presence: " + e.getMessage());
		        s.takess("Dtc2_AddToCart"+string);
	 			logger.log(LogStatus.FAIL, string+" not found ");
				Allure.addAttachment("Screenshot take succesfully", e.getMessage());
	 			System.out.println("screenshot taken successfully");
	 			throw e;
		    }
         
         int qty = dogsproduct.getQuantityForItem(string);
         try {
             assertEquals(qty, 1, "Expected quantity 1 for item " + string + " but found " + qty);
             logger.log(LogStatus.PASS, "verified quantity"+ string);
             Allure.step("tc2 passed");
         } catch (AssertionError e) {
             System.out.println("Assertion failed for quantity check: " + e.getMessage());
             s.takess("Dtc2_AddToCart"+string);
 			logger.log(LogStatus.FAIL, string+" quantity error ");
 			System.out.println("screenshot taken successfully");
			Allure.addAttachment("Screenshot take succesfully", e.getMessage());
 			throw e;
         }
	}

}
