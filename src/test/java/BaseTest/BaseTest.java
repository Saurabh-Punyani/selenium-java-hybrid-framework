package BaseTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import driver.DriverFactory;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import utils.ScreenshotUtil;

public class BaseTest {
    protected WebDriver getDriver(){
            return DriverFactory.getDriver();
    }

    @Parameters("browser")
    @BeforeMethod
    public void setup(@Optional("chrome") String browser){
        DriverFactory.initDriver(browser);
        DriverFactory.getDriver().get(ConfigReader.getProperties("baseUrl"));
    }

    @AfterMethod
    public void tearDown(ITestResult result){
        if(result.getStatus()==ITestResult.FAILURE){
            ScreenshotUtil.captureScreenshot(result.getTestName());
        }
        DriverFactory.getDriver().quit();
        DriverFactory.unload();
        }
    }

