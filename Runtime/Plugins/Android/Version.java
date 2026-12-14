package io.teak.sdk.wrapper;

import io.teak.sdk.Unobfuscable;
import java.util.Collections;
import java.util.Map;

// The Teak SDK finds this class and map() by name, so R8 must not rename or strip them.
public class Version implements Unobfuscable {
    public static Map<String, Object> map() {
        return Collections.singletonMap("unity", "4.3.18.beta1-13-g4c498f3");
    }
}
