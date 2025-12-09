package pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	 WebDriver driver;
	 WebDriverWait wait;

	public HomePage(WebDriver driver)
	{
		this.driver=driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	}
	public void clickEnterTheStore()
	{
		driver.get("https://petstore.octoperf.com");
		driver.findElement(By.linkText("Enter the Store")).click();
	}
	public void login()
	{
		driver.findElement(By.linkText("Sign In")).click();
		driver.findElement(By.name("password")).clear();
		driver.findElement(By.name("username")).sendKeys("john124");
		
		driver.findElement(By.name("password")).sendKeys("Pass1234");
		

		driver.findElement(By.xpath("//*[@id=\"Catalog\"]/form/input")).click();
	}
	public void clickDogs()
	{
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"SidebarContent\"]/a[2]/img")));

		driver.findElement(By.xpath("//*[@id=\"SidebarContent\"]/a[2]/img")).click();
	}
	public void clickBirds()
	{
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"SidebarContent\"]/a[5]/img")));

		driver.findElement(By.xpath("//*[@id=\"SidebarContent\"]/a[5]/img")).click();
	}
	public void clickCats()
	{
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"SidebarContent\"]/a[3]/img")));

		driver.findElement(By.xpath("//*[@id=\"SidebarContent\"]/a[3]/img")).click();
	}
}