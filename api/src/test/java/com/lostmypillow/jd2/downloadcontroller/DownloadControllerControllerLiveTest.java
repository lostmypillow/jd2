package com.lostmypillow.jd2.downloadcontroller;

import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.client.RestClient;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

@SpringBootTest
class DownloadControllerControllerLiveTest {

    @Autowired
    private DownloadControllerController controller;

    @BeforeAll
    static void checkJd2Running() {
        Assumptions.assumeTrue(isJd2Reachable(), "JD2 is not running on http://localhost:3128");
    }

    private static boolean isJd2Reachable() {
        try {
            return RestClient.create("http://localhost:3128")
                    .get().uri("/help").retrieve().toBodilessEntity().getStatusCode().is2xxSuccessful();
        } catch (Exception e) {
            return false;
        }
    }

    @Test
    void getCurrentStateReturnsString() {
        var result = controller.getCurrentState().getBody();
        IO.println("getCurrentState => " + result);
        assertInstanceOf(String.class, result);
    }

    @Test
    void startReturnsBoolean() {
        var result = controller.start().getBody();
        IO.println("start => " + result);
        assertInstanceOf(Boolean.class, result);
    }

    @Test
    void stopReturnsBoolean() {
        var result = controller.stop().getBody();
        IO.println("stop => " + result);
        assertInstanceOf(Boolean.class, result);
    }
}

