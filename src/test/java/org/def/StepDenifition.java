package org.def;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.base.BaseClass;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class StepDenifition extends BaseClass {
	
	 public static WebDriver driver;
	 @Given("User launch the the Browser")
	public void user_launch_the_the_Browser() {
	   driver=new ChromeDriver();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
	   
	}
    @When("User enter the valid url for face")
	public void user_enter_the_valid_url_for_face() {
	   driver.get("https://www.facebook.com/");
	}

	@When("User enter the vaild username and vaild password")
	public void user_enter_the_vaild_username_and_vaild_password() throws IOException {
		
   WebElement username = driver.findElement(By.id("email"));
   String use = excelData("C:\\Users\\edi7n\\workspace\\DataTable\\src\\test\\java\\org\\base\\testdata.xlsx","Sheet1",3,0);
   username.sendKeys(use);
	
		
   WebElement pass = driver.findElement(By.name("pass"));
   String password = excelData("C:\\Users\\edi7n\\workspace\\DataTable\\src\\test\\java\\org\\base\\testdata.xlsx", "Sheet1",3,1);
   pass.sendKeys(password);
	    
	}

	@Then("User click the login button")
	public void user_click_the_login_button()  {

	driver.findElement(By.name("login")).click();
	
	driver.close();
		
	    
	}

}
