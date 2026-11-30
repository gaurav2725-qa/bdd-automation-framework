package com.bdd.automation.hooks;

import com.bdd.automation.steps.ScenarioContext;
import com.bdd.automation.wiremock.WireMockServerManager;
import io.cucumber.java.AfterAll;
import io.cucumber.java.After;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Hooks {

    private static final Logger logger =
            LoggerFactory.getLogger(Hooks.class);

    private final ScenarioContext context;

    public Hooks(ScenarioContext context) {
        this.context = context;
    }

    @BeforeAll
    public static void startLocalApi() {
        WireMockServerManager.startServer();
    }

    @AfterAll
    public static void stopLocalApi() {
        WireMockServerManager.stopServer();
    }

    @Before
    public void beforeScenario(Scenario scenario) {
        logger.info("========== SCENARIO STARTING ==========");
        logger.info("Scenario: {}", scenario.getName());
    }

    @After
    public void afterScenario(Scenario scenario) {
        if (scenario.isFailed()) {
            logger.error("SCENARIO FAILED: {}", scenario.getName());

            if (context.getLastResponse() != null) {
                logger.error("Last response status: {}",
                        context.getLastResponse().statusCode());
                logger.error("Last response body: {}",
                        context.getLastResponse().getBody().asString());
            }
        } else {
            logger.info("SCENARIO PASSED: {}", scenario.getName());
        }
        logger.info("========== SCENARIO COMPLETE ==========");
    }
}