package com.quantumheal.utils;

import com.assertthat.selenium_shutterbug.core.Shutterbug;
import com.quantumheal.driver.DriverFactory;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class ShutterbugUtils {
    public byte[] takeFullPageScreenshotAsByte() {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        Shutterbug.shootPage(DriverFactory.getDriver());
        return baos.toByteArray();
    }
}
