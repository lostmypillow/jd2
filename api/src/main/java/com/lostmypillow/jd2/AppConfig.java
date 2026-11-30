package com.lostmypillow.jd2;

import com.lostmypillow.jd2.downloadcontroller.DownloadControllerClient;
import com.lostmypillow.jd2.downloadsv2.DownloadsV2Client;
import com.lostmypillow.jd2.linkgrabberv2.LinkGrabberClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.support.RestClientHttpServiceGroupConfigurer;
import org.springframework.web.service.registry.ImportHttpServices;

/**
 * Registers the core JD2 HTTP service clients and configures their base URL.
 */
@Configuration
@ImportHttpServices({
        LinkGrabberClient.class,
        DownloadsV2Client.class,
        DownloadControllerClient.class
})
public class AppConfig {
    @Bean
    public RestClientHttpServiceGroupConfigurer groupConfigurer(
            @Value("${jd_instance.url:http://localhost:3128}") String baseUrl) {
        return groups -> groups.forEachClient((group, builder) -> builder.baseUrl(baseUrl));
    }
}
