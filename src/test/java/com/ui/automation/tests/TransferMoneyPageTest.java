package com.ui.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.ui.automation.base.BaseTest;
import com.ui.automation.pages.AccountSummaryPageObjects;
import com.ui.automation.pages.LoginPageObjects;
import com.ui.automation.pages.TransferMoneyPageObjects;

public class TransferMoneyPageTest extends BaseTest {

    AccountSummaryPageObjects accountSummaryPageObjects;
    TransferMoneyPageObjects transferMoneyPageObjects;
    LoginPageObjects loginPageObjects;

    @Test
    public void successfulTransferMoneyTest() {
        accountSummaryPageObjects = new AccountSummaryPageObjects(page);
        transferMoneyPageObjects = new TransferMoneyPageObjects(page);
        loginPageObjects = new LoginPageObjects(page);
        page.navigate("http://localhost:3000");
        loginPageObjects.successfulLoginToApplication("Admin", "admin123");
        Assert.assertEquals(accountSummaryPageObjects.verifyWelcomeAdminLabel(), "Welcome, Admin!");
        accountSummaryPageObjects.clickOnTransferMoneyButton();
        Assert.assertEquals(transferMoneyPageObjects.verifyTransferMoneyPageHeader(), "Transfer Money");
        transferMoneyPageObjects.enterToAccountNumber("1234567890");
        transferMoneyPageObjects.enterToAmount("100");
        transferMoneyPageObjects.clickOnSubmitTransferButton();
        transferMoneyPageObjects.verifyTransferSuccessfulMessage();
    }
}
