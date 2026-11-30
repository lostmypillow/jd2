package com.lostmypillow.jd2.linkgrabberv2;

import com.lostmypillow.jd2.structure.CrawledLink;
import com.lostmypillow.jd2.structure.Jd2Response;
import com.lostmypillow.jd2.structure.LinkCollectingJob;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

import java.util.List;

/**
 * HTTP client for JD2's {@code /linkgrabberv2} collector endpoints.
 */
@HttpExchange("/linkgrabberv2")
public interface LinkGrabberClient {

    /** Submits links to the collector using a JSON-stringified {@code AddLinksQuery}. */
    @PostExchange("/addLinks")
    Jd2Response<LinkCollectingJob> addLinks(@RequestParam("query") String query);

    /** Returns {@code true} if JD2 is currently crawling/collecting links. */
    @GetExchange("/isCollecting")
    Jd2Response<Boolean> isCollecting();

    /** Lists crawled links in the collector using a JSON-stringified {@code CrawledLinkQuery}. */
    @PostExchange("/queryLinks")
    Jd2Response<List<CrawledLink>> queryLinks(@RequestParam("queryParams") String queryParams);

    /** Moves the given JSON-stringified link and package ID arrays to the download list. */
    @PostExchange("/moveToDownloadlist")
    void moveToDownloadlist(
            @RequestParam("linkIds") String linkIds,
            @RequestParam("packageIds") String packageIds
    );

    /** Clears all links and packages from the collector. */
    @PostExchange("/clearList")
    Jd2Response<Boolean> clearList();
}
