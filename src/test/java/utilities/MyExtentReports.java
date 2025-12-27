package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;

public class MyExtentReports implements ITestListener,ISuiteListener {
	
	static ExtentSparkReporter reporter;
	
	static ExtentReports reports;
	
	ExtentTest test;
	
	String reportsPath;
	
	File file;
	
	String date;
	
	//
	//
	
	public void onStart(ISuite suite)
	{
		System.out.println("Started Test Execution");
//String browser =context.getCurrentXmlTest().getParameter("browser");
		
		//String os =context.getCurrentXmlTest().getParameter("os");
		SimpleDateFormat df = new SimpleDateFormat("yyyyMMddddhhmmss");
		
		Date dt = new Date();
		
		 date = df.format(dt);
		
		 reportsPath = ".\\Reports"+ "\\TestReports"+ date + ".html";
		
		System.out.println("The File Path is : "+ reportsPath);
		
		

		 file = new File(reportsPath);
			
			reporter = new ExtentSparkReporter(file);
			
		reporter.config().setDocumentTitle("AutomationTest");
		
		reporter.config().setDocumentTitle("FirstWebApplication");
		
		reporter.config().setTheme(Theme.STANDARD);
		
		reports = new ExtentReports();
		
		reports.attachReporter(reporter);
		
		reports.setSystemInfo("System Name", "HP OMEN");
		
		reports.setSystemInfo("Tester Name", "Raguram");
		
		//reports.setSystemInfo("OS", os);
		
		//reports.setSystemInfo("Browser", browser);
		
		/*
		 * List<String> groups = context.getCurrentXmlTest().getIncludedGroups();
		 * 
		 * if(!groups.isEmpty()) {
		 * 
		 * reports.setSystemInfo("groups", groups.toString());
		 * 
		 * 
		 * }
		 */ 
		
		
		
		
		
		
		
	}
	
	public void onTestSuccess(ITestResult result)
	{
		test = reports.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		
		test.log(Status.PASS, result.getName() + "Execution is Successful");
		System.out.println("Passed Test Execution");
	}

	public void onTestFailure(ITestResult result)
	{
		test = reports.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		
		test.log(Status.FAIL, result.getName() + result.getThrowable().getMessage() + "Execution is Failed");
		
		
		
		test.addScreenCaptureFromPath(new BaseClass().attachScreenshot(result.getName()));
		
		System.out.println("Failed Test Execution");
	}

	public void onTestSkipped(ITestResult result)
	{
		test = reports.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		
		test.log(Status.SKIP, result.getName() + "Execution is Skipped");
		
		System.out.println("Skipped Test Execution");
	}

	
	public void onFinish(ISuite suite)
	{
		reports.flush();
		System.out.println("Completed Test Execution");
		
		
		try {
			
			String path = System.getProperty("user.dir")+"\\Reports"+ "\\TestReports"+ date + ".html";
			
			File file1 = new File(path);
			Desktop.getDesktop().browse(file1.toURI());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
