package com.bdd.automation.steps;

import io.restassured.response.Response;

public class ScenarioContext {

    private Response lastResponse;
    private String lastCreatedId;

    public Response getLastResponse() {
        return lastResponse;
    }

    public void setLastResponse(Response response) {
        this.lastResponse = response;
    }

    public String getLastCreatedId() {
        return lastCreatedId;
    }

    public void setLastCreatedId(String id) {
        this.lastCreatedId = id;
    }
}