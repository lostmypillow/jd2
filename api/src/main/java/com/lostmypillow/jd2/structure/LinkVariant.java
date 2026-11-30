package com.lostmypillow.jd2.structure;

/**
 * Variant metadata (e.g. quality/format) attached to a crawled link.
 */
public record LinkVariant(
    String iconKey,
    String id,
    String name
) {}
