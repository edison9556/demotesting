package org.def;

import org.base.BaseClass;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;


import gherkin.ast.ScenarioOutline;
import io.cucumber.core.api.Scenario;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends BaseClass{

	
	
	@Before(order=1)
public void method1() {
		
		time();
	}
	@Before(order=2)
public  void method2() {
		
		time();	
	}
	
	@After(order=1)
public  void method3(Scenario s) {
		
		
		if (s.isFailed()) {
			TakesScreenshot t=(TakesScreenshot)driver;
			byte[] scr = t.getScreenshotAs(OutputType.BYTES);
			s.embed(scr, "image/png");
		}	
		
		
	}
}
