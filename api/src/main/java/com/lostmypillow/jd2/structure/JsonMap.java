package com.lostmypillow.jd2.structure;

import java.util.HashMap;
import java.util.Map;

/**
 * Generic key-value map for dynamic {@code infoMap} fields returned by JD2.
 */
public class JsonMap extends HashMap<String, Object> {
    public JsonMap() {
        super();
    }

    public JsonMap(Map<String, ?> m) {
        super(m);
    }
}
