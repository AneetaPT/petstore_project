package utilities;

import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class report {
	public static ExtentReports extent;
	public static ExtentTest logger;
  @Test
  public void f() {
  }
  @BeforeSuite
  public void beforeSuite() {
	  extent = new ExtentReports("C:\\selenium\\petstore_project\\extentreports\\reports.html");

  }
  @AfterSuite
  public void afterSuite() {
	  extent.flush();

  }

}
