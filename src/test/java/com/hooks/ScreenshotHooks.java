package com.hooks;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.driver.DriverManager;
import com.util.LoggerUtil;
import com.util.WaitUtils;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;

public class ScreenshotHooks {

    private static final Logger log = LoggerUtil.getLogger(ScreenshotHooks.class);

    /**
     * order = 2 → runs BEFORE tearDown (order=1) in @After hooks.
     * Screenshot must be taken before the browser is quit.
     */
    @After(order = 2)
    public void captureScreenshotOnFailure(Scenario scenario) {
        if (scenario.isFailed() && DriverManager.getDriver() != null) {
            try {
                log.warn("Scenario FAILED: {}", scenario.getName());

                // Wait for page to settle before screenshot
                WaitUtils.waitForPageLoad();
                Thread.sleep(300);

                // Attach to Extent Report via scenario
                byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver())
                        .getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "Failure Screenshot");
                log.info("Screenshot attached to Extent Report");

                // Also save locally to /screenshots folder
                saveScreenshotLocally(scenario);

            } catch (Exception e) {
                log.error("Screenshot capture failed: {}", e.getMessage(), e);
            }
        } else {
            log.info("Scenario PASSED: {}", scenario.getName());
        }
    }

    private void saveScreenshotLocally(Scenario scenario) throws IOException {
        File screenshot = ((TakesScreenshot) DriverManager.getDriver())
                .getScreenshotAs(OutputType.FILE);

        String folderPath = System.getProperty("user.dir") + "/screenshots";
        File folder = new File(folderPath);
        if (!folder.exists()) folder.mkdirs();

        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String fileName = folderPath + "/"
                + scenario.getName().replaceAll("[^a-zA-Z0-9]", "_")
                + "_" + timestamp + ".png";

        Files.copy(screenshot.toPath(), new File(fileName).toPath());
        log.info("Screenshot saved locally: {}", fileName);
    }
}
