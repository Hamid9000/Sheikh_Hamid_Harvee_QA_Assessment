package listeners;

import driver.DriverManager;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        WebDriver driver = DriverManager.getDriver();

        if (driver == null) {
            return;
        }

        try {

            String testName = result.getMethod().getMethodName();

            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS")
                    .format(new Date());

            File source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            File folder = new File("screenshots");

            folder.mkdirs();

            File destination = new File(folder,
                    testName + "_" + timestamp + ".png");

            Files.copy(source.toPath(), destination.toPath());

            // Attach screenshot to Allure Report
            try (InputStream screenshot =
                         Files.newInputStream(destination.toPath())) {

                Allure.addAttachment(
                        "Failure Screenshot",
                        "image/png",
                        screenshot,
                        ".png"
                );
            }

            System.out.println("Screenshot saved: " + destination);

        } catch (Exception e) {

            System.err.println("Screenshot capture failed: " + e.getMessage());
        }
    }
}