package pageobjects;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class productsSelection {
	 WebDriver driver;
  
	public productsSelection(WebDriver driver)
	{
		this.driver=driver;
	}
	public List<String> getProductNames()
	{
		List<WebElement> elems = driver.findElements( By.xpath("//*[@id=\"Catalog\"]/table/tbody/tr/td[2]"));
        return elems.stream().map(WebElement::getText).map(String::trim).collect(Collectors.toList());
	}
	public List<String> getId()
	{
		List<WebElement> elems = driver.findElements( By.xpath("//*[@id=\"Catalog\"]/table/tbody/tr/td[1]"));
        return elems.stream().map(WebElement::getText).map(String::trim).collect(Collectors.toList());
	}
	public List<String> getItemId()
	{
		
		List<WebElement> elems = driver.findElements( By.xpath("//*[@id=\"Catalog\"]/table/tbody/tr/td[1]"));
        return elems.stream().map(WebElement::getText).map(String::trim).collect(Collectors.toList());
	}
	public List<String> getItemFromCart()
	{
		
		List<WebElement> elems = driver.findElements( By.xpath("//*[@id=\"Cart\"]/form/table/tbody/tr[2]/td[1]"));
        return elems.stream().map(WebElement::getText).map(String::trim).collect(Collectors.toList());
	}

    public List<WebElement> getAllProductLinks() {
        return driver.findElements(By.xpath("//*[@id=\"Catalog\"]/table/tbody/tr/td[1]/a"));
    }

    public void clickProductByIndex(int idx) {
        getAllProductLinks().get(idx).click();
    }
}



   
    
