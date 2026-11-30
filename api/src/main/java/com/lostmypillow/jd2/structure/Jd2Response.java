package com.lostmypillow.jd2.structure;

/**
 * Standard JD2 API response envelope wrapping {@code data}.
 */
public record Jd2Response<T>(T data) {
}
