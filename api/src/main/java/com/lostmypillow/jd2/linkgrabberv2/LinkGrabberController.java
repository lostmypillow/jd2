package com.lostmypillow.jd2.linkgrabberv2;

import com.lostmypillow.jd2.structure.AddLinksQuery;
import com.lostmypillow.jd2.structure.CrawledLink;
import com.lostmypillow.jd2.structure.CrawledLinkQuery;
import com.lostmypillow.jd2.structure.LinkCollectingJob;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

/**
 * REST endpoints mirroring JD2's {@code /linkgrabberv2} collector API.
 */
@RestController
@RequestMapping("/v1/linkgrabberv2")
public class LinkGrabberController {

    private final LinkGrabberClient client;
    private final ObjectMapper objectMapper;

    public LinkGrabberController(LinkGrabberClient client, ObjectMapper objectMapper) {
        this.client = client;
        this.objectMapper = objectMapper;
    }

    /** Request payload for {@code /addLinks}. */
    public record AddLinksRequest(String links, String packageName, String destinationFolder) {}

    /** Request payload for {@code /moveToDownloadlist}. */
    public record MoveToDownloadlistRequest(List<Long> linkIds, List<Long> packageIds) {}

    /** Adds links to the collector and returns the created crawling job. */
    @PostMapping("/addLinks")
    public ResponseEntity<LinkCollectingJob> addLinks(@RequestBody AddLinksRequest request) {
        var query = new AddLinksQuery(request.links(), request.packageName(), request.destinationFolder());
        return ResponseEntity.ok(client.addLinks(objectMapper.writeValueAsString(query)).data());
    }

    /** Returns whether the collector is currently crawling links. */
    @GetMapping("/isCollecting")
    public ResponseEntity<Boolean> isCollecting() {
        return ResponseEntity.ok(client.isCollecting().data());
    }

    /** Lists all links currently in the collector. */
    @GetMapping("/queryLinks")
    public ResponseEntity<List<CrawledLink>> queryLinks() {
        var queryParams = objectMapper.writeValueAsString(new CrawledLinkQuery());
        return ResponseEntity.ok(client.queryLinks(queryParams).data());
    }

    /** Moves the specified links and/or packages from the collector to the download list. */
    @PostMapping("/moveToDownloadlist")
    public ResponseEntity<Void> moveToDownloadlist(@RequestBody MoveToDownloadlistRequest request) {
        var linkIds = request.linkIds() != null ? request.linkIds() : List.<Long>of();
        var packageIds = request.packageIds() != null ? request.packageIds() : List.<Long>of();
        client.moveToDownloadlist(
                objectMapper.writeValueAsString(linkIds),
                objectMapper.writeValueAsString(packageIds)
        );
        return ResponseEntity.ok().build();
    }

    /** Clears all items from the collector. */
    @PostMapping("/clearList")
    public ResponseEntity<Boolean> clearList() {
        return ResponseEntity.ok(client.clearList().data());
    }
}
