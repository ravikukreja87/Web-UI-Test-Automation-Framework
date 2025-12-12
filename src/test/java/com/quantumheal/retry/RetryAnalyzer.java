// src/test/java/com/quantumheal/retry/RetryAnalyzer.java
package com.quantumheal.retry;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {
    private int counter = 0;
    private static final int MAX_RETRY = 3;

    @Override
    public boolean retry(ITestResult result) {
        if (!result.isSuccess()) {
            if (counter < MAX_RETRY) {
                counter++;
                result.setStatus(ITestResult.FAILURE);
                return true;
            }
        }
        return false;
    }
}