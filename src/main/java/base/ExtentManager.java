package base;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class ExtentManager {
    private static ExtentReports extent;
    private static Map<Long, ExtentTest> extentTestMap = new HashMap<>();
    
    public synchronized static ExtentReports getReporter() {
        if (extent == null) {
            // Set up the report path
//            String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
            String reportName = "Test-Report-" + "ExtentReport" + ".html";
            ExtentSparkReporter htmlReporter = new ExtentSparkReporter(System.getProperty("user.dir") + "/test-output/" +"/ExtentReport/"+ reportName);
            
            // Configure the report
            htmlReporter.config().setDocumentTitle("Automation Test Report");
            htmlReporter.config().setReportName("Functional Test Report");
            htmlReporter.config().setTheme(Theme.STANDARD);
            
            extent = new ExtentReports();
            extent.attachReporter(htmlReporter);
            extent.setSystemInfo("Host Name", "http://127.0.0.1:4723/");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("User Name", "Manish Kumar");
        }
        return extent;
    }
    
    public static synchronized ExtentTest getTest() {
        return extentTestMap.get(Thread.currentThread().getId());
    }
    
    public static synchronized ExtentTest startTest(String testName, String desc) {
        ExtentTest test = getReporter().createTest(testName, desc);
        extentTestMap.put(Thread.currentThread().getId(), test);
        return test;
    }
    
    public static synchronized void endTest() {
        getReporter().flush();
    }
    
    public static synchronized void removeTest() {
        extentTestMap.remove(Thread.currentThread().getId());
    }
}