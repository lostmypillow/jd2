package com.lostmypillow.jd2.downloadcontroller;

import com.lostmypillow.jd2.structure.Jd2Response;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

/**
 * HTTP client for JD2's {@code /downloadcontroller} endpoints (start, stop, and state).
 */
@HttpExchange("/downloadcontroller")
public interface DownloadControllerClient {

    /** Returns the current download controller state (e.g. IDLE, RUNNING). */
    @GetExchange("/getCurrentState")
    Jd2Response<String> getCurrentState();

    /** Starts queued downloads in JD2. */
    @PostExchange("/start")
    Jd2Response<Boolean> start();

    /** Stops active downloads in JD2. */
    @PostExchange("/stop")
    Jd2Response<Boolean> stop();
}
