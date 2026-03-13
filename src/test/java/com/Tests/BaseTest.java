package com.Tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.Base.DriverFactory;
import com.Utilities.ConfigReader;

import java.util.Properties;

public class BaseTest {

    public WebDriver driver;
    public Properties prop;

    @BeforeMethod
    public void setup() {

        prop = ConfigReader.initProp();

        driver = DriverFactory.initDriver(prop.getProperty("browser"));

        driver.get(prop.getProperty("url"));
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
           
        }
    }
}