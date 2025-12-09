package pageobjects;


import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import stepdefinition.Hooks;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class utilities {
    private final WebDriver driver;
    private final WebDriverWait wait;
    productsSelection dogs=new productsSelection(Hooks.driver);
    

    public utilities(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    
    public void openProductByProductId(String productId)
    {
    	
    	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"Catalog\"]/table/tbody/tr")));
    	List<String> names = dogs.getId();
    	for (int i = 0; i < names.size(); i++) {
            String link = names.get(i);
            System.out.println(link);
            
            if (link.equalsIgnoreCase(productId.trim())) {
                
                WebElement productLink = driver.findElement(By.xpath("//*[@id=\"Catalog\"]/table/tbody/tr[" + (i + 2) + "]/td[1]/a"));
                productLink.click(); 
                return;
            }
    	}
        throw new NotFoundException("Product with productId '" + productId + "' not found on category page");
		
    }
    
    public void addItemByItemId(String itemId) {
    	
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"Catalog\"]/table/tbody/tr")));
        List<String> names = dogs.getItemId();
    	for (int i = 0; i < names.size(); i++) {
            String link = names.get(i);
            System.out.println(link);
            
            if (link.equalsIgnoreCase(itemId.trim())) {
                
                WebElement addLink = driver.findElement(By.xpath("//*[@id=\"Catalog\"]/table/tbody/tr[" + (i + 2) + "]/td[5]/a"));
                addLink.click(); 
                return;
            }
    	}
    	throw new NotFoundException("Item with itemId '" + itemId + "' not found in variant list");
    }
    
    
    public boolean isItemPresent(String itemId) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"Cart\"]")));

        
        List<String> names = dogs.getItemFromCart();
    	for (int i = 0; i < names.size(); i++) {
            String link = names.get(i);
            System.out.println(link);
            
            if (link.equalsIgnoreCase(itemId.trim())) {
              
                return true;
            }
    	}
        return false;
    }
    
    
    public int getQuantityForItem(String itemId) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"Cart\"]")));
        List<String> names = dogs.getItemFromCart();
    	for (int i = 0; i < names.size(); i++) {
            String link = names.get(i);
            System.out.println(link);
            
            if (link.equalsIgnoreCase(itemId.trim())) {
            	 WebElement qtyInput =  driver.findElement(By.xpath("//*[@id=\"Cart\"]/form/table/tbody/tr[" + (i + 2) + "]/td[5]/input"));
            			
               String qtyValue = qtyInput.getAttribute("value");
                return Integer.parseInt(qtyValue);
            }
    	}
        return 0;
    }

    public void removeItem(String itemId) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"Cart\"]")));

        List<String> names = dogs.getItemFromCart();
    	for (int i = 0; i < names.size(); i++) {
            String link = names.get(i);
            System.out.println(link);
            
            if (link.equalsIgnoreCase(itemId.trim())) {
            	 WebElement removeLink =  driver.findElement(By.xpath("//*[@id=\"Cart\"]/form/table/tbody/tr[" + (i + 2) + "]/td[8]/a"));
            	 
               removeLink.click();
               return;
            }
    	}
        

        throw new NotFoundException("Item not found to remove: " + itemId);
    }

    public void changeQuantity(String itemId, String qty) {
    	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"Cart\"]")));

    	 List<String> names = dogs.getItemFromCart();
     	for (int i = 0; i < names.size(); i++) {
             String link = names.get(i);
             System.out.println(link);
             
             if (link.equalsIgnoreCase(itemId.trim())) {
             	 WebElement qtyBox =  driver.findElement(By.xpath("//*[@id=\"Cart\"]/form/table/tbody/tr[" + (i + 2) + "]/td[5]/input"));
             	
               qtyBox.clear();
               System.out.println(qtyBox.getAttribute("value"));
               qtyBox.sendKeys(qty);
               System.out.println(qtyBox.getAttribute("value"));
             
               driver.findElement(By.xpath("//*[@id=\"Cart\"]/form/table/tbody/tr[" + (names.size()+2) + "]/td[1]/input")).click();
               return;	
                
             }
     	}
       
    }
    public boolean checkout(String itemId) {
    	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"Cart\"]")));

        //List<WebElement> rows = driver.findElements(By.xpath("//*[@id=\"Cart\"]/form/table/tbody/tr/td[1]/a"));
      
       WebElement checkout=driver.findElement(By.xpath("//*[@id=\"Cart\"]/a"));
        List<String> names = dogs.getItemFromCart();
    	for (int i = 0; i < names.size(); i++) {
            String link = names.get(i);
            System.out.println(link);
            if (link.equalsIgnoreCase(itemId.trim())) {
                System.out.println("inside for loop");

            	 WebElement qtyBox = driver.findElement(By.xpath("//*[@id=\"Cart\"]/form/table/tbody/tr["+(i+2)+"]/td[4]"));
               String stock=qtyBox.getText();
               System.out.println(stock);
               if(stock.equals("false"))
               {
               	checkout.click();
               	String currenturl=driver.getCurrentUrl();
               	if(currenturl.contains("Order.action"))
               	{
               		driver.findElement(By.xpath("//*[@id=\"Catalog\"]/form/input")).click();
               		driver.findElement(By.xpath("//*[@id=\"Catalog\"]/a")).click();
               		return false;
               	}
               }
            
               else
               {
               	checkout.click();
               	return true;
               }
            }
            
    	}
        return false;
}
        


       
    
}