package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrangeHrmAssign {

    public OrangeHrmAssign(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(name = "username")
    private WebElement username;

    @FindBy(name = "password")
    private WebElement password;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginBtn;

    public void login(String user, String pass) {
        username.sendKeys(user);
        password.sendKeys(pass);
        loginBtn.click();
    }


    @FindBy(xpath = "//h6[text()='Dashboard']")
    private WebElement dashboardText;

    public boolean isDashboardDisplayed() {
        return dashboardText.isDisplayed();
    }


    @FindBy(xpath = "//span[text()='Admin']")
    private WebElement adminMenu;

    @FindBy(xpath = "//button[normalize-space()='Add']")
    private WebElement addUserBtn;

    @FindBy(xpath = "//input[@placeholder='Username']")
    private WebElement adminUsername;

    public void openAdmin() {
        adminMenu.click();
    }

    public void addUser(String user) {
        addUserBtn.click();
        adminUsername.sendKeys(user);
    }


    @FindBy(xpath = "//span[text()='PIM']")
    private WebElement pimMenu;

    @FindBy(xpath = "//button[text()=' Add ']")
    private WebElement addEmployeeBtn;

    @FindBy(name = "firstName")
    private WebElement firstName;

    @FindBy(name = "lastName")
    private WebElement lastName;

    public void addEmployee(String fName, String lName) {
        pimMenu.click();
        addEmployeeBtn.click();
        firstName.sendKeys(fName);
        lastName.sendKeys(lName);
    }


    @FindBy(xpath = "//span[text()='Leave']")
    private WebElement leaveMenu;

    @FindBy(xpath = "//a[text()='Apply']")
    private WebElement applyLeaveLink;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement applyBtn;

    public void applyLeave() {
        leaveMenu.click();
        applyLeaveLink.click();
        applyBtn.click();
    }


    @FindBy(xpath = "//p[@class='oxd-userdropdown-name']")
    private WebElement profileIcon;

    @FindBy(xpath = "//a[text()='Logout']")
    private WebElement logoutBtn;

    public void logout() {
        profileIcon.click();
        logoutBtn.click();
    }
}