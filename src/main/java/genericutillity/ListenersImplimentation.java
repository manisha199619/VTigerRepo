package genericutillity;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenersImplimentation implements ITestListener{
	ExtentReports reports;
	ExtentTest test;
	JavaUtility jUtil=new JavaUtility();
	String dateTimeStamp=jUtil.getCalendarDetails("dd-MM-YYYY  hh-mm-ss");

	@Override
	public void onTestStart(ITestResult result) {
	String methodName=result.getMethod().getMethodName();
		System.out.println(methodName+"Test method excuted successfully");
		Reporter.log(methodName+"Test method excuted successfully");
		//creating fields in the extent reports for every test method getting executed
		test=reports.createTest(methodName);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		//Fetching method name of the test method during rub time
		String methodName=result.getMethod().getMethodName();
		//The below message get printed in the console output window
		System.out.println(methodName+"Test method excuted successfully");
		//The below message will get logged in TestNG report
		Reporter.log(methodName+"Test method excuted successfully");
		//Logging the status as PASS in the extent reports for the test method getting failed
		test.log(Status.PASS,methodName+"--executed successfully");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String methodName=result.getMethod().getMethodName();
		System.out.println(methodName+ "Test method failed");
		Reporter.log(methodName+"Test method  failed");
		//logging the status as FAIL in the extent reports for the test method getting failed
		test.log(Status.FAIL,methodName+"--failed");
		//logging the information i.e throwable message in the extent reports for the failed test method
		test.log(Status.INFO, result.getThrowable());
		//creating screenshot name with method name and date time stamp to make the name unique everytime
		
		 String screenshotName=methodName+"--"+dateTimeStamp;
		 SeleniumUtility sUtil=new SeleniumUtility();
		 try {
		 String path=sUtil.takeScreenshotOfWebPage(BaseClass.sDriver, screenshotName);
		 test.addScreenCaptureFromPath(path);
		 }catch(IOException e) {
			 e.printStackTrace();
		 }
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String methodName=result.getMethod().getMethodName();
		System.out.println(methodName+"Test method skipped");
		Reporter.log(methodName+"Test method skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
	
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		
	}

	@Override
	public void onStart(ITestContext context) {
		
		System.out.println("suite exection started");
		ExtentSparkReporter reporter=new ExtentSparkReporter(".\\Report\\report1 "+dateTimeStamp+".html");
		reporter.config().setDocumentTitle("vTiger Execution Report");		
		reporter.config().setReportName("vTiger Report");
		reporter.config().setTheme(Theme.DARK);
		
		reports=new ExtentReports();
		reports.attachReporter(reporter);
		reports.setSystemInfo("Base URL","http://localhost:8888");
		reports.setSystemInfo("Base Platform","Window");
		reports.setSystemInfo("Base Browser","chrome");
		reports.setSystemInfo("Test Engineer","Manisha");
		
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("suite exection ended");
		reports.flush();
	}

}
