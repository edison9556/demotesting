package org.runner;

import java.io.File;
import java.util.LinkedList;
import java.util.List;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;



public class Jvm {
	
	
	public static void jvmReporter(String path) { 
		
		
		
		File f =new File("src\\test\\resources\\JvmReport");
		
	
		Configuration c =new Configuration(f, "JvmReport");
		c.addClassifications("Window","10");
		c.addClassifications("Selenium","Tester");
		c.addClassifications("Tester","Edi");
		
		
		
		List<String> l=new LinkedList<>();
		l.add(path);
		
		ReportBuilder r=new ReportBuilder(l, c);
		r.generateReports();
		
		
		
	
		
		
		
		
		
		
		
		
		
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
