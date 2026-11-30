package com.lostmypillow.jd2.structure;

/**
 * JD2 wire payload for {@code /linkgrabberv2/addLinks}.
 */
public record AddLinksQuery(
        Boolean assignJobID,
        Boolean autoExtract,
        Boolean autostart,
        String[] dataURLs,
        Boolean deepDecrypt,
        String destinationFolder,
        String downloadPassword,
        String extractPassword,
        String links,
        Boolean overwritePackagizerRules,
        String packageName,
        Priority priority,
        String sourceUrl
) {
    public AddLinksQuery(String links, String packageName, String destinationFolder) {
        this(
                true,
                null,
                false,
                null,
                null,
                destinationFolder,
                null,
                null,
                links,
                null,
                packageName,
                null,
                null
        );
    }
}
