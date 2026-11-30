package com.lostmypillow.jd2.downloadsv2;

import com.lostmypillow.jd2.structure.DownloadLink;
import com.lostmypillow.jd2.structure.Jd2Response;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

import java.util.List;

/**
 * HTTP client for JD2's {@code /downloadsV2} endpoints.
 */
@HttpExchange("/downloadsV2")
public interface DownloadsV2Client {

    /** Queries links currently in JD2's download list using a JSON-stringified {@code LinkQuery}. */
    @PostExchange("/queryLinks")
    Jd2Response<List<DownloadLink>> queryLinks(@RequestParam("queryParams") String queryParams);

//    /** Removes the given JSON-stringified link and package ID arrays from the download list. */
//    @PostExchange("/removeLinks")
//    void removeLinks(
//            @RequestParam("linkIds") String linkIds,
//            @RequestParam("packageIds") String packageIds
//    );

    /** Cleans up links/packages from the download list and optionally deletes their files on disk. */
    @PostExchange("/cleanup")
    void cleanup(
            @RequestParam("linkIds") String linkIds,
            @RequestParam("packageIds") String packageIds,
            @RequestParam("action") String action,
            @RequestParam("mode") String mode,
            @RequestParam("selectionType") String selectionType
    );
}
