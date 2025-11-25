package hrms.lib;

import org.openqa.selenium.WebDriver;

public class Global {
	
	public WebDriver driver;
	//Provide Test Data/elements
	
	//**********Test Data*****************
	public String url="https://ctcorphyd.com/SureshIT/login.php";
	public String password = "sureshit";
	public String username = "sureshit";
	
	//add emp
	public String efname = "Fredex";
	public String elname = "dome";
	
	//*****Objects/Elements/locators*********
	public String textbox_username = "txtUserName";
	public String textbox_password = "txtPassword";
	public String login_button = "Submit";
	public String logout_link = "Logout";
	public String frame = "rightMenu";
	public String add_button = "//input[@value='Add']";
	public String textbox_efname = "txtEmpFirstName";
	public String textbox_elname = "txtEmpLastName";
	public String save_button = "//input[@value='Save']";

}
