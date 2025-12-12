// src/test/java/com/quantumheal/utils/ScenarioContext.java
package com.quantumheal.utils;

import io.cucumber.java.Scenario;
import java.util.HashMap;
import java.util.Map;

public class ScenarioContext {
    private static final ThreadLocal<Scenario> scenario = new ThreadLocal<>();
    private static final ThreadLocal<Map<String, Object>> context = ThreadLocal.withInitial(HashMap::new);

    public static void setScenario(Scenario s) { scenario.set(s); }
    public static Scenario getScenario() { return scenario.get(); }

    public static void set(String key, Object value) { context.get().put(key, value); }
    public static Object get(String key) { return context.get().get(key); }
}