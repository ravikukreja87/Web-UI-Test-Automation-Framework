// src/test/java/com/quantumheal/config/CucumberSpringConfig.java
package com.quantumheal.config;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.testng.AbstractTestNGSpringContextTests;

@SpringBootTest(classes = com.quantumheal.QuantumHealApplication.class)
public class CucumberSpringConfig extends AbstractTestNGSpringContextTests {
}