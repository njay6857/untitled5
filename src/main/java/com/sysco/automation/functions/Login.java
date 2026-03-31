package com.sysco.automation.functions;

import com.sysco.automation.pages.LoginPage;

public class Login {
    static LoginPage loginPage = new LoginPage();

    public static void loadYourApplication(String customerNumber) {
        //this parameter is passed as an example.
        loginPage.loadYourApplication();
        loginPage.sleep();
    }

    public static void loadYourApplicationInQLabV2() {
        loginPage.loadYourApplicationInQLabV2();
        loginPage.sleep();
    }

    public static boolean isSyscoLogoDisplayed() {
        return loginPage.isSyscoLogoDisplayed();
    }

    public static void quitApplication() {
        loginPage.quitApplication();
    }
}
