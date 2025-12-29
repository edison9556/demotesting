package org.def;
import java.time.Duration;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition2 {
	
	public static WebDriver driver;
	
	@Given("User will launch the Chrome Brower")
	public void userWillLaunchTheChromeBrower() {
	   driver=new ChromeDriver();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
	}
    @When("User enter the amazon url")
	public void userEnterTheAmazonUrl() {
		driver.get("https://www.amazon.in/");
	//    driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();
	}
    @SuppressWarnings("unlikely-arg-type")
	@When("In search box user will search iphone")
	public void inSearchBoxUserWillSearchIphone() {
    	
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone15");
		driver.findElement(By.id("nav-search-submit-button")).click();
		driver.findElement(By.xpath("//span[text()='iPhone 15 (128 GB) - Black']")).click();
	
		String page1 = driver.getWindowHandle();
		
		Set<String> page2 = driver.getWindowHandles();
		
		for (String string : page2) {
			if (!equals(page1)) {
				driver.switchTo().window(string);
			}}}
    
    @Then("User should give add cart the product")
	public void userShouldGiveAddCartTheProduct() {
    	
	   driver.findElement(By.id("submit.add-to-cart")).click();
	  
	   driver.close();
	}



}
