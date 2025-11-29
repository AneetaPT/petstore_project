package utilities;

import org.apache.commons.io.FileUtils;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.google.common.io.Files;

public class screenshots {
	WebDriver driver;
	public screenshots(WebDriver driver)
	{
		this.driver=driver;
	}
	public void takess(String filename) throws IOException
	{
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File dest = new File("C:\\selenium\\petstore_project\\screenshots\\"+filename+".png");
        FileUtils.copyFile(src, dest);
	}
}
