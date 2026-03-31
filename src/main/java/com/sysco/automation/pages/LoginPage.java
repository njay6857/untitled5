package com.sysco.automation.pages;

import com.sysco.automation.common.Constants;
import com.syscolab.qe.core.ui.SyscoLabUI;
import com.syscolab.qe.core.ui.web.SyscoLabWUI;
import org.openqa.selenium.By;
import org.openqa.selenium.remote.DesiredCapabilities;

public class LoginPage {

    static SyscoLabUI syscoLabUI;
    private By imgSysco = By.xpath("//img[@alt=\"Sysco\"]");

    /**
     * Execute test on Chrome browser
     */
    public static void loadYourApplication() {
        syscoLabUI = new SyscoLabWUI(Constants.BROWSER);
        syscoLabUI.maximizeWindow();
        syscoLabUI.navigateTo(Constants.APP_URL);
        syscoLabUI.setTimeOut(45);
    }

    /**
     * Execute test QLab v2 platform
     * If you need to enable Auto Healing you need to pass true parameter in the code line 30
     */
    public static void loadYourApplicationInQLabV2() {
        DesiredCapabilities desiredCapabilities = new DesiredCapabilities();
        desiredCapabilities.setBrowserName(Constants.BROWSER);
        syscoLabUI = new SyscoLabWUI(desiredCapabilities, true); //Auto healing parameter
        syscoLabUI.maximizeWindow();
        syscoLabUI.navigateTo(Constants.APP_URL);
        syscoLabUI.setTimeOut(45);
    }

    public boolean isSyscoLogoDisplayed() {
        return syscoLabUI.isDisplayed(imgSysco);
    }

    public void quitApplication() {
        if (syscoLabUI != null)
            syscoLabUI.quit();
    }

    public void sleep() {
        syscoLabUI.sleep(200);
    }
}
