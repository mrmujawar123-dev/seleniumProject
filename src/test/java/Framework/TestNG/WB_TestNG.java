package Framework.TestNG;

import java.io.FileInputStream;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class WB_TestNG {
	WebDriver driver;
	
	@BeforeClass
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
	}
	@AfterClass
	public void teardown() {
		driver.close();
		driver.quit();
	}
	
	@Test
	public void TC001() {
		//FileInputStream file = new FileInputStream()
		driver.get("https://ctcorphyd.com/SureshIT/login.php");
		driver.findElement(By.name("txtUserName")).sendKeys("sureshit");
		driver.findElement(By.name("txtPassword")).sendKeys("sureshit");
		driver.findElement(By.xpath("//input[@type='Submit']")).click();
		System.out.println("Logged in HRMS");
		Reporter.log("Login Completed");
		
		Reporter.log(driver.getTitle());
		driver.findElement(By.linkText("Logout")).click();
		System.out.println("Logged out successfull");
		Reporter.log("Logout Completed");
		
	}

}
