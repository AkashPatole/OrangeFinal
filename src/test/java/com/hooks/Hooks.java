package com.hooks;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.ThreadContext;

import com.driver.DriverManager;
import com.driver.WebDriverFactory;
import com.util.ConfigReaderUtil;
import com.util.LoggerUtil;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    private static final Logger log = LoggerUtil.getLogger(Hooks.class);

    @Before(order = 1)
    public void setUp(Scenario scenario) {
        // Add scenario name to thread context for traceable logs
        ThreadContext.put("scenario", scenario.getName());

        log.info("=================================================");
        log.info("STARTING SCENARIO: {}", scenario.getName());
        log.info("Tags: {}", scenario.getSourceTagNames());
        log.info("=================================================");

        // Read browser from config.properties — fallback to chrome
//        String browser = System.getProperty("browser",
//                ConfigReaderUtil.get("BROWSER", "chrome"));
        
        String browser = ConfigReaderUtil.get("BROWSER", "chrome");

        log.info("Launching browser: {}", browser);
        WebDriverFactory.initDriver(browser);
        log.info("Browser launched and maximized successfully");
    }

    @After(order = 1)
    public void tearDown(Scenario scenario) {
        log.info("Closing browser for scenario: {}", scenario.getName());
        DriverManager.quitDriver();
        log.info("=================================================");

        // Clear thread context after scenario
        ThreadContext.clearAll();
    }
}
