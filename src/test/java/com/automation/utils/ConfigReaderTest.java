package com.automation.utils;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ConfigReaderTest {

    @Test
    public void verifyStringProperty() {

        Assert.assertEquals(ConfigReader.getProperty("browser.name"),"chrome");
    }

    @Test
    public void verifyIntegerProperty() {

        Assert.assertEquals(ConfigReader.getIntProperty("timeout.page.load"),60);
    }

    @Test
    public void verifyBooleanProperty() {

        Assert.assertFalse( ConfigReader.getBooleanProperty("browser.headless"));

        Assert.assertTrue( ConfigReader.getBooleanProperty("browser.maximize"));
    }

    @Test(expectedExceptions = IllegalStateException.class)
    public void verifyMissingProperty() {

        ConfigReader.getProperty("invalid.key");
    }
}