package com.lostmypillow.jd2;

import com.lostmypillow.jd2.downloadcontroller.DownloadControllerController;
import com.lostmypillow.jd2.downloadsv2.DownloadsV2Controller;
import com.lostmypillow.jd2.downloadsv2.DownloadsV2Controller.CleanupRequest;
import com.lostmypillow.jd2.linkgrabberv2.LinkGrabberController;
import com.lostmypillow.jd2.linkgrabberv2.LinkGrabberController.AddLinksRequest;
import com.lostmypillow.jd2.linkgrabberv2.LinkGrabberController.MoveToDownloadlistRequest;
import com.lostmypillow.jd2.structure.CrawledLink;
import com.lostmypillow.jd2.structure.DownloadLink;
import org.awaitility.Awaitility;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.client.RestClient;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Live end-to-end test of the core loop against a running JD2 instance on {@code http://localhost:3128}.
 * Skips automatically if {@code http://localhost:3128/help} is not reachable.
 */
@SpringBootTest
class CoreLoopIntegrationTest {

    @Autowired
    private LinkGrabberController linkGrabberController;

    @Autowired
    private DownloadsV2Controller downloadsV2Controller;

    @Autowired
    private DownloadControllerController downloadControllerController;

    @BeforeAll
    static void checkJd2Running() {
        boolean reachable;
        try {
            var status = RestClient.create("http://localhost:3128")
                    .get()
                    .uri("/help")
                    .retrieve()
                    .toBodilessEntity()
                    .getStatusCode();
            reachable = status.is2xxSuccessful();
        } catch (Exception e) {
            reachable = false;
        }
        IO.println("JD2 localhost:3128/help reachable => " + reachable);
        Assumptions.assumeTrue(reachable, "JD2 is not running on http://localhost:3128");
    }

    record CurrentLists(List<CrawledLink> linkgrabber, List<DownloadLink> downloads) {}

    CurrentLists getCurrentList() {
        IO.println();
        var linkgrabberList = linkGrabberController.queryLinks().getBody();
        IO.println("jd2 linkgrabber list => " + linkgrabberList);
        var downloadLinkList = downloadsV2Controller.queryLinks().getBody();
        IO.println("jd2 download list => " + downloadLinkList);
        IO.println();
        return new CurrentLists(linkgrabberList, downloadLinkList);
    }
    @Test
    void fullCoreLoopWorksAgainstLiveJd2() throws InterruptedException {
        var cleared = linkGrabberController.clearList().getBody();
        IO.println("Clearing jd2 linkgrabber list, jd2 says " + cleared);

        var job = linkGrabberController.addLinks(
                new AddLinksRequest("https://github.com/octocat/Hello-World/archive/refs/heads/master.zip", "CoreLoopTest", "/downloads")
        ).getBody();
        IO.println("Sent add links request to jd2, jd2 says " + job);
        assertNotNull(job);

        Thread.sleep(2000);
        var crawledLinks = Awaitility.await()
                .atMost(Duration.ofSeconds(20))
                .pollInterval(Duration.ofSeconds(1))
                .until(() -> {
                    var list = getCurrentList();
                    return list.linkgrabber();
                }, links -> links != null && !links.isEmpty());
        assert crawledLinks != null;
        assertFalse(crawledLinks.isEmpty());

        var firstLink = crawledLinks.getFirst();
        var moveResponse = linkGrabberController.moveToDownloadlist(
                new MoveToDownloadlistRequest(List.of(firstLink.uuid()), List.of())
        );
        IO.println("Moved link of UUID "+  + firstLink.uuid() + " to download list, jd2 says " + moveResponse);
        Thread.sleep(1000);
        var downloadLinks = Awaitility.await()
                .atMost(Duration.ofSeconds(10))
                .pollInterval(Duration.ofSeconds(1))
                .until(() -> {
                    var list = getCurrentList();
                    return list.downloads();
                }, links -> links != null && !links.isEmpty());
        assert downloadLinks != null;
        assertFalse(downloadLinks.isEmpty());

        var started = downloadControllerController.start().getBody();
        IO.println("Sent start downloads command to jd2, jd2 says " + started);
        assertEquals(Boolean.TRUE, started);

        Thread.sleep(2000);
        var state = downloadControllerController.getCurrentState().getBody();
        IO.println("jd2 says current downloadcontroller state is " + state);
        assertNotNull(state);

        var stopped = downloadControllerController.stop().getBody();
        IO.println("Stopped jd2 downloads, jd2 says " + stopped);

        var downloadIds = downloadLinks.stream().map(dl -> dl.uuid()).toList();
        downloadsV2Controller.cleanup(new CleanupRequest(downloadIds, List.of(), true));
        IO.println("Cleaned up jd2 download list and deleted files => " + downloadIds);
    }
}
