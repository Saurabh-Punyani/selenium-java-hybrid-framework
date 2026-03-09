package utils;

import driver.DriverFactory;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;

public class ScreenshotUtil {

    public static String captureScreenshot(String testName){

        TakesScreenshot ts = (TakesScreenshot) DriverFactory.getDriver();
        File src = ts.getScreenshotAs(OutputType.FILE);
        String directoryPath = System.getProperty("user.dir")
                + File.separator + "screenshots";

        File directory = new File(directoryPath);
        if(!directory.exists()){
            directory.mkdirs();
        }


        String path = directoryPath + File.separator + testName + ".png";
        File dest = new File(path);

        try{
            FileHandler.copy(src,dest);
        }catch (IOException e){
            e.printStackTrace();
        }
        return path;
    }
}
