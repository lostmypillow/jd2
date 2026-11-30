package com.lostmypillow.jd2.downloadcontroller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST endpoints mirroring JD2's {@code /downloadcontroller} API.
 */
@RestController
@RequestMapping("/v1/downloadcontroller")
public class DownloadControllerController {

    private final DownloadControllerClient client;

    public DownloadControllerController(DownloadControllerClient client) {
        this.client = client;
    }

    /** Returns the current download controller state. */
    @GetMapping("/getCurrentState")
    public ResponseEntity<String> getCurrentState() {
        return ResponseEntity.ok(client.getCurrentState().data());
    }

    /** Starts downloading queued links. */
    @PostMapping("/start")
    public ResponseEntity<Boolean> start() {
        return ResponseEntity.ok(client.start().data());
    }

    /** Stops active downloads. */
    @PostMapping("/stop")
    public ResponseEntity<Boolean> stop() {
        return ResponseEntity.ok(client.stop().data());
    }
}

