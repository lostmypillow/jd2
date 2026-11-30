package com.lostmypillow.jd2;

import com.lostmypillow.jd2.downloadcontroller.DownloadControllerClient;
import com.lostmypillow.jd2.downloadcontroller.DownloadControllerController;
import com.lostmypillow.jd2.downloadsv2.DownloadsV2Client;
import com.lostmypillow.jd2.downloadsv2.DownloadsV2Controller;
import com.lostmypillow.jd2.linkgrabberv2.LinkGrabberClient;
import com.lostmypillow.jd2.linkgrabberv2.LinkGrabberController;
import com.lostmypillow.jd2.structure.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class CoreLoopControllerTest {

    private MockMvc mockMvc;

    @Mock
    private LinkGrabberClient linkGrabberClient;

    @Mock
    private DownloadsV2Client downloadsV2Client;

    @Mock
    private DownloadControllerClient downloadControllerClient;

    @BeforeEach
    void setUp() {
        var objectMapper = new ObjectMapper();
        mockMvc = MockMvcBuilders.standaloneSetup(
                new LinkGrabberController(linkGrabberClient, objectMapper),
                new DownloadsV2Controller(downloadsV2Client, objectMapper),
                new DownloadControllerController(downloadControllerClient)
        ).build();
    }

    @Test
    void addLinksSerializesQueryAndReturnsJob() throws Exception {
        var queryCaptor = ArgumentCaptor.forClass(String.class);
        when(linkGrabberClient.addLinks(queryCaptor.capture()))
                .thenReturn(new Jd2Response<>(new LinkCollectingJob(42L)));

        var response = mockMvc.perform(post("/v1/linkgrabberv2/addLinks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"links":"https://example.com/file.zip","packageName":"MyPkg"}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(42))
                .andReturn()
                .getResponse()
                .getContentAsString();

        IO.println("addLinks query sent to JD2 => " + queryCaptor.getValue());
        IO.println("addLinks response => " + response);
    }

    @Test
    void queryCollectorLinksReturnsList() throws Exception {
        var link = new CrawledLink(
                AvailableLinkState.ONLINE, 1024L, null, null, true,
                "example.com", "file.zip", 10L, Priority.DEFAULT,
                "https://example.com/file.zip", 99L, null, false, null, 99L
        );
        var queryParamsCaptor = ArgumentCaptor.forClass(String.class);
        when(linkGrabberClient.queryLinks(queryParamsCaptor.capture()))
                .thenReturn(new Jd2Response<>(List.of(link)));

        var response = mockMvc.perform(get("/v1/linkgrabberv2/queryLinks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].uuid").value(99))
                .andExpect(jsonPath("$[0].name").value("file.zip"))
                .andReturn()
                .getResponse()
                .getContentAsString();

        IO.println("collector queryLinks params sent to JD2 => " + queryParamsCaptor.getValue());
        IO.println("collector queryLinks response => " + response);
    }

    @Test
    void moveToDownloadlistSerializesIdArrays() throws Exception {
        var result = mockMvc.perform(post("/v1/linkgrabberv2/moveToDownloadlist")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"linkIds":[99],"packageIds":[10]}
                                """))
                .andExpect(status().isOk())
                .andReturn();

        var linkIdsCaptor = ArgumentCaptor.forClass(String.class);
        var packageIdsCaptor = ArgumentCaptor.forClass(String.class);
        verify(linkGrabberClient).moveToDownloadlist(linkIdsCaptor.capture(), packageIdsCaptor.capture());

        IO.println("moveToDownloadlist linkIds sent to JD2 => " + linkIdsCaptor.getValue());
        IO.println("moveToDownloadlist packageIds sent to JD2 => " + packageIdsCaptor.getValue());
        IO.println("moveToDownloadlist status => " + result.getResponse().getStatus());
    }

    @Test
    void queryDownloadLinksAndStartDownload() throws Exception {
        var dl = new DownloadLink(null, "file.zip", 99L);
        when(downloadsV2Client.queryLinks(argThat(q -> q.startsWith("{"))))
                .thenReturn(new Jd2Response<>(List.of(dl)));
        when(downloadControllerClient.start()).thenReturn(new Jd2Response<>(true));

        var linksResponse = mockMvc.perform(get("/v1/downloadsV2/queryLinks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].uuid").value(99))
                .andReturn()
                .getResponse()
                .getContentAsString();

        var startResponse = mockMvc.perform(post("/v1/downloadcontroller/start"))
                .andExpect(status().isOk())
                .andExpect(content().string("true"))
                .andReturn()
                .getResponse()
                .getContentAsString();

        IO.println("downloadsV2 queryLinks response => " + linksResponse);
        IO.println("downloadcontroller start response => " + startResponse);
    }
}
