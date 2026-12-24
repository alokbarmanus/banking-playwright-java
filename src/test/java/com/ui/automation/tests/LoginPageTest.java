package com.ui.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.ui.automation.base.BaseTest;
import com.ui.automation.pages.AccountSummaryPageObjects;
import com.ui.automation.pages.LoginPageObjects;

public class LoginPageTest extends BaseTest {

    LoginPageObjects loginPageObjects;
    AccountSummaryPageObjects accountSummaryPageObjects;

    @Test
    public void loginToOnlineBankingApplication() {
        loginPageObjects = new LoginPageObjects(page);
        accountSummaryPageObjects = new AccountSummaryPageObjects(page);
        page.navigate("http://localhost:3000");
        Assert.assertEquals(loginPageObjects.verifyParentPageHeader(), "JPMorgan Chase");
        Assert.assertEquals(loginPageObjects.verifyChildPageHeader(), "Online Banking");
        loginPageObjects.enterUsename("Admin");
        loginPageObjects.enterPassword("admin123");
        loginPageObjects.clickOnLoginButton();
        Assert.assertEquals(accountSummaryPageObjects.verifyWelcomeAdminLabel(), "Welcome, Admin!");
    }
}
