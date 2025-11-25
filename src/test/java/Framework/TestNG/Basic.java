package Framework.TestNG;

import org.testng.annotations.Test;

public class Basic {
	@Test(priority=1)
	public void login() {
		System.out.println("Login Completed");
	}
	@Test(priority=2)
	public void logout() {
		System.out.println("Logout completed");
	}
	
	@Test(priority=3)
	public void addNewEmp() {
		System.out.println("Emp added");
	}
	
	@Test(priority=4)
	public void deleteEmp() {
		System.out.println("deleted emp");
	}

}
