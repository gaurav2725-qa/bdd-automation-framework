package com.bdd.automation.wiremock;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.core.WireMockConfiguration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

public final class WireMockServerManager {

    private static final Logger logger =
            LoggerFactory.getLogger(WireMockServerManager.class);
    private static final int PORT = 8090;
    private static WireMockServer server;

    private WireMockServerManager() {}

    public static void startServer() {
        if (server != null && server.isRunning()) {
            return;
        }
        server = new WireMockServer(
                WireMockConfiguration.wireMockConfig().port(PORT));
        server.start();
        configureStubs();
        logger.info("Local BDD API fixture started on port {}", PORT);
    }

    public static void stopServer() {
        if (server != null && server.isRunning()) {
            server.stop();
            logger.info("Local BDD API fixture stopped");
        }
    }

    private static void configureStubs() {
        server.stubFor(get(urlEqualTo("/api/users/2"))
                .willReturn(okJson("""
                        {"data":{"id":2,"email":"janet.weaver@reqres.in"}}
                        """)));
        server.stubFor(get(urlPathEqualTo("/api/users"))
                .willReturn(okJson("""
                        {"page":1,"total":12,"data":[]}
                        """)));
        server.stubFor(get(urlEqualTo("/api/users/999"))
                .willReturn(aResponse().withStatus(404).withBody("{}")));
        server.stubFor(post(urlEqualTo("/api/users"))
                .willReturn(created().withHeader("Content-Type",
                        "application/json").withBody("""
                        {"name":"Gaurav","job":"Senior SDET","id":"101"}
                        """)));
        server.stubFor(put(urlEqualTo("/api/users/2"))
                .willReturn(okJson("""
                        {"name":"Gaurav Updated","job":"Principal SDET"}
                        """)));
    }
}
