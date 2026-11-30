package com.lostmypillow.jd2.downloadsv2;

import com.lostmypillow.jd2.structure.DownloadLink;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.client.RestClient;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

@SpringBootTest
class DownloadsV2ControllerLiveTest {

    @Autowired
    private DownloadsV2Controller controller;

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
    void queryLinksReturnsListOfDownloadLinks() {
        var result = controller.queryLinks().getBody();
        IO.println("downloadsV2 queryLinks => " + result);
        assertInstanceOf(List.class, result);
        if (!result.isEmpty()) {
            assertInstanceOf(DownloadLink.class, result.getFirst());
        }
    }
}

