	package com.Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.Pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
       
    public void loginTest() throws InterruptedException {
    	
    	LoginPage lp = new LoginPage(driver);
    	
    	lp.login("sivakumargcs@gmail.com", "12345");
    	
    }
}