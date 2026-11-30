package com.lostmypillow.jd2.structure;

/**
 * JD2 wire filter for {@code /downloadsV2/queryLinks}.
 */
public record LinkQuery(
    Boolean addedDate,
    Boolean bytesLoaded,
    Boolean bytesTotal,
    Boolean comment,
    Boolean enabled,
    Boolean eta,
    Boolean extractionStatus,
    Boolean finished,
    Boolean finishedDate,
    Boolean host,
    long[] jobUUIDs,
    Integer maxResults,
    long[] packageUUIDs,
    Boolean password,
    Boolean priority,
    Boolean running,
    Boolean skipped,
    Boolean speed,
    Integer startAt,
    Boolean status,
    Boolean url
) {
    public LinkQuery() {
        this(
                null,   // addedDate
                true,   // bytesLoaded
                true,   // bytesTotal
                null,   // comment
                true,   // enabled
                true,   // eta
                null,   // extractionStatus
                true,   // finished
                null,   // finishedDate
                true,   // host
                null,   // jobUUIDs
                -1,     // maxResults (-1 = all)
                null,   // packageUUIDs
                null,   // password
                null,   // priority
                true,   // running
                null,   // skipped
                true,   // speed
                0,      // startAt
                true,   // status
                true    // url
        );
    }
}
