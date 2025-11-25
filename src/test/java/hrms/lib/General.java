package hrms.lib;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;

import hrms.utility.Log;

public class General extends Global{
	//This Class: Is use to provide All reusable method/function to the whole application
	//User Define: 
	
	public void openApplication() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.navigate().to(url);
		System.out.println("Opened HRMS Application "); //console 
		Reporter.log("Application opened"); // html report
		Log.info("Application opened");
		
	}
	public void closeApplication() {
		driver.close();
		driver.quit();
		System.out.println("Closed Application");
		Log.info("Application closed");
		
	}
	
	public void login() {
		driver.findElement(By.name(textbox_username)).sendKeys(password);
		driver.findElement(By.name(textbox_password)).sendKeys(username);
		driver.findElement(By.name(login_button)).click();
		System.out.println("Login Completed");
		Log.info("login completed");
	}
	
	public void logout() {
		driver.findElement(By.linkText(logout_link)).click();
		System.out.println("Logged out successfull");
		Log.info("Logout completed");
			
	}
	
	public void enterFrame() {
		driver.switchTo().frame(frame);
		System.out.println("Enter into frame");
		Log.info("Enter into frame");
	}
	
	public void exitFrame() {
		driver.switchTo().defaultContent();
		System.out.println("Exite from Frame");
		Log.info("Exit from Frame");
	}
	
	public void addNewEmp() {
		driver.findElement(By.xpath(add_button)).click();
		driver.findElement(By.name(textbox_efname)).sendKeys(efname);
		driver.findElement(By.name(textbox_elname)).sendKeys(elname);
		driver.findElement(By.xpath(save_button)).click();
		
		System.out.println("new Employee Added");
		Log.info("new Employee Added");
	}

}
