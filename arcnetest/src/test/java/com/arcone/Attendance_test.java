package com.arcone;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.MobileCapabilityType;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class AttendanceTest {
    private AndroidDriver driver;
    private WebDriverWait wait;

    @BeforeClass
    public void setUp() throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();
        Object MobileCapabilityType;
        caps.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
        caps.setCapability(MobileCapabilityType.PLATFORM_VERSION, "15");
        caps.setCapability(MobileCapabilityType.DEVICE_NAME, "Nothing Phone 3a");
        caps.setCapability("automationName", "UiAutomator2");
        caps.setCapability("appPackage", "com.arcone.arcone");
        caps.setCapability("appActivity", "com.arcone.arcone.MainActivity");
        caps.setCapability("noReset", true);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), caps);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void filterAttendanceOnLeave() {
        clickElement(By.xpath("//android.widget.TextView[@text='HR']"));
        clickElement(By.xpath("//android.widget.TextView[@text='My Attendance']"));

        clickElement(By.id("com.arcone.arcone:id/fromDateInput"));
        clickElement(By.xpath("//android.widget.Button[@text='OK']"));

        clickElement(By.id("com.arcone.arcone:id/toDateInput"));
        clickElement(By.xpath("//android.widget.Button[@text='OK']"));

        clickElement(By.id("com.arcone.arcone:id/statusDropdown"));
        clickElement(By.xpath("//android.widget.CheckedTextView[@text='On Leave']"));

        clickElement(By.id("com.arcone.arcone:id/applyFilterButton"));
    }

    private void clickElement(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.click();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
