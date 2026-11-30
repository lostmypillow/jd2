package com.lostmypillow.jd2.linkgrabberv2;

import com.lostmypillow.jd2.linkgrabberv2.LinkGrabberController.AddLinksRequest;
import com.lostmypillow.jd2.linkgrabberv2.LinkGrabberController.MoveToDownloadlistRequest;
import com.lostmypillow.jd2.structure.CrawledLink;
import com.lostmypillow.jd2.structure.LinkCollectingJob;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.web.client.RestClient;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class LinkGrabberControllerLiveTest {

    @Autowired
    private LinkGrabberController controller;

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
    void addLinksReturnsLinkCollectingJob() {
        var result = controller.addLinks(
                new AddLinksRequest("https://github.com/octocat/Hello-World/archive/refs/heads/master.zip", "TestPkg", "/downloads")
        ).getBody();
        IO.println("addLinks => " + result);
        assertInstanceOf(LinkCollectingJob.class, result);
    }

    @Test
    void isCollectingReturnsBoolean() {
        var result = controller.isCollecting().getBody();
        IO.println("isCollecting => " + result);
        assertInstanceOf(Boolean.class, result);
    }

    @Test
    void queryLinksReturnsListOfCrawledLinks() {
        var result = controller.queryLinks().getBody();
        IO.println("linkgrabberv2 queryLinks => " + result);
        assertInstanceOf(List.class, result);
        if (!result.isEmpty()) {
            assertInstanceOf(CrawledLink.class, result.getFirst());
        }
    }

    @Test
    void moveToDownloadlistReturnsOk() {
        var response = controller.moveToDownloadlist(new MoveToDownloadlistRequest(List.of(), List.of()));
        IO.println("moveToDownloadlist status => " + response.getStatusCode());
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void clearListReturnsBoolean() {
        var result = controller.clearList().getBody();
        IO.println("clearList => " + result);
        assertInstanceOf(Boolean.class, result);
    }
}

