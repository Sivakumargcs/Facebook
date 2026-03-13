package com.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    WebDriver driver;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    @FindBy(name="email")
    WebElement email;
    
    @FindBy(name="pass")
    WebElement password;
    
    @FindBy(xpath="//*[@id=\"login_form\"]/div/div[1]/div/div[3]/div/div/div")
    WebElement login;

    // Page Actions
    public String getLoginPageTitle() {
        return driver.getTitle();
    }
    
    public void login(String username, String pwd) {
    	email.clear();
    	email.sendKeys(username);
    	password.clear();
    	password.sendKeys(pwd);
    	login.click();
    }
}