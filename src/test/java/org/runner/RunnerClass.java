package org.runner;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.CucumberOptions.SnippetType;


@RunWith(Cucumber.class)
@CucumberOptions(
		
		features ="src\\test\\resources\\Feature\\Gherkin.feature",
		glue="org.def",
		snippets = SnippetType.CAMELCASE,
       
        
        plugin = {"json:src\\test\\resources\\JsonReport\\amazonreport.json",
        		"rerun:src\\test\\resources\\Re-runReport\\re.text"
        		
        })

public class RunnerClass {
	
	@AfterClass
	public static void  report() {
		Jvm.jvmReporter("src\\test\\resources\\JsonReport\\amazonreport.json");
	}
}
