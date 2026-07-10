package com.bdd.automation.steps;

import com.bdd.automation.client.ApiClient;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

public class UserSteps {

    private static final Logger logger =
            LoggerFactory.getLogger(UserSteps.class);

    private final ScenarioContext context;

    public UserSteps(ScenarioContext context) {
        this.context = context;
    }

    @Given("the API base URL is configured")
    public void theApiBaseUrlIsConfigured() {
        logger.info("API base URL configured and ready");
    }

    @When("I send a GET request to {string}")
    public void iSendAGetRequestTo(String endpoint) {
        logger.info("Sending GET request to: {}", endpoint);
        Response response = ApiClient.get(endpoint);
        context.setLastResponse(response);
    }

    @When("I send a POST request to {string} with body:")
    public void iSendAPostRequestToWithBody(String endpoint,
                                            String body) {
        logger.info("Sending POST request to: {}", endpoint);
        Response response = ApiClient.post(endpoint, body);
        context.setLastResponse(response);
    }

    @When("I send a PUT request to {string} with body:")
    public void iSendAPutRequestToWithBody(String endpoint,
                                           String body) {
        logger.info("Sending PUT request to: {}", endpoint);
        Response response = ApiClient.put(endpoint, body);
        context.setLastResponse(response);
    }

    @When("I send a DELETE request to {string}")
    public void iSendADeleteRequestTo(String endpoint) {
        logger.info("Sending DELETE request to: {}", endpoint);
        Response response = ApiClient.delete(endpoint);
        context.setLastResponse(response);
    }

    @Then("the response status code should be {int}")
    public void theResponseStatusCodeShouldBe(int expectedCode) {
        int actualCode = context.getLastResponse().statusCode();
        logger.info("Verifying status code: expected={}, actual={}",
                expectedCode, actualCode);
        Assert.assertEquals(actualCode, expectedCode,
                "Status code mismatch");
    }

    @And("the response should contain field {string} with value {string}")
    public void theResponseShouldContainFieldWithValue(String field,
                                                       String value) {
        String actualValue = context.getLastResponse()
                .jsonPath()
                .getString(field);
        logger.info("Verifying field '{}': expected='{}', actual='{}'",
                field, value, actualValue);
        Assert.assertEquals(actualValue, value,
                "Field value mismatch for: " + field);
    }
}