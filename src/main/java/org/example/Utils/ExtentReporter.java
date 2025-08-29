package org.example.Utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporter {

    static ExtentReports extent;

    public static ExtentReports getReporterObject(){

        String path = System.getProperty("user.dir")+"\\Report\\report.html";
        ExtentSparkReporter reporter = new ExtentSparkReporter(path);
        reporter.config().setReportName("PS Penilaian Automation");
        reporter.config().setDocumentTitle("Automation Result");

        extent = new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("Tester", "Visi Prima QA");

        return  extent;

    }

}
