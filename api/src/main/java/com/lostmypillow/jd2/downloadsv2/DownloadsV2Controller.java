package com.lostmypillow.jd2.downloadsv2;

import com.lostmypillow.jd2.structure.DownloadLink;
import com.lostmypillow.jd2.structure.LinkQuery;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

/**
 * REST endpoints mirroring JD2's {@code /downloadsV2} API.
 */
@RestController
@RequestMapping("/v1/downloadsV2")
public class DownloadsV2Controller {

    private final DownloadsV2Client downloadsClient;
    private final ObjectMapper objectMapper;

    public DownloadsV2Controller(DownloadsV2Client downloadsClient, ObjectMapper objectMapper) {
        this.downloadsClient = downloadsClient;
        this.objectMapper = objectMapper;
    }

    /** Request payload for {@code /cleanup}. */
    public record CleanupRequest(List<Long> linkIds, List<Long> packageIds, boolean deleteFiles) {}

    /** Lists all links currently in JD2's download list. */
    @GetMapping("/queryLinks")
    public ResponseEntity<List<DownloadLink>> queryLinks() {
        var queryParams = objectMapper.writeValueAsString(new LinkQuery());
        return ResponseEntity.ok(downloadsClient.queryLinks(queryParams).data());
    }

//    /** Removes the specified links and/or packages from JD2's download list (does not delete files on disk). */
//    @PostMapping("/removeLinks")
//    public ResponseEntity<Void> removeLinks(@RequestBody RemoveLinksRequest request) {
//        var linkIds = request.linkIds() != null ? request.linkIds() : List.<Long>of();
//        var packageIds = request.packageIds() != null ? request.packageIds() : List.<Long>of();
//        downloadsClient.removeLinks(
//                objectMapper.writeValueAsString(linkIds),
//                objectMapper.writeValueAsString(packageIds)
//        );
//        return ResponseEntity.ok().build();
//    }

    /** Removes links/packages from JD2's download list and optionally deletes their files on disk. */
    @PostMapping("/cleanup")
    public ResponseEntity<Void> cleanup(@RequestBody CleanupRequest request) {
        var linkIds = request.linkIds() != null ? request.linkIds() : List.<Long>of();
        var packageIds = request.packageIds() != null ? request.packageIds() : List.<Long>of();
        var mode = request.deleteFiles() ? "REMOVE_LINKS_AND_DELETE_FILES" : "REMOVE_LINKS_ONLY";
        var selectionType = (linkIds.isEmpty() && packageIds.isEmpty()) ? "ALL" : "SELECTED";
        downloadsClient.cleanup(
                objectMapper.writeValueAsString(linkIds),
                objectMapper.writeValueAsString(packageIds),
                "DELETE_ALL",
                mode,
                selectionType
        );
        return ResponseEntity.ok().build();
    }
}
