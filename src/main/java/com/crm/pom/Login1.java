package com.crm.pom;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
public class Login1 {
	
	@FindBy(name = "username")
	private WebElement username1;  // for security we need declare private
	@FindBy(css = "input[type='password']")
	private WebElement password1;	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement login_button1;	
	public Login1(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}	
	public WebElement username1() {
		return username1;		
	}	
	public WebElement password1() {
		return password1;	
	}
	public WebElement login_button1() {
		return login_button1;
		
	}
		
}
