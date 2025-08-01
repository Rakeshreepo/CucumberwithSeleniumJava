package com.env;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.utils.DriverManager;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	
    @Before(order = 0)
    public void initBrowser() {
        WebDriver driver = DriverManager.getDriver();
        driver.manage().window().maximize();
    }

    @Before(order = 1)
    public void login() {
        WebDriver driver = DriverManager.getDriver();
        driver.get("https://livetest.uandiholidays.net/default.aspx");
        driver.findElement(By.id("TxtEmailAgent")).sendKeys("1000.test1@uandiholidays.com");
        driver.findElement(By.id("TxtPassAgent")).sendKeys("1234");
        driver.findElement(By.id("BtnAgentLogin")).click();
    }

    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }

}
