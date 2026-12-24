package com.ui.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.ui.automation.base.BaseTest;
import com.ui.automation.pages.AccountSummaryPageObjects;
import com.ui.automation.pages.LoginPageObjects;

public class AccountSummaryPageTest extends BaseTest {

    AccountSummaryPageObjects accountSummaryPageObjects;
    LoginPageObjects loginPageObjects;

    @Test
    public void verifyElementsInAccountSummaryPage() {
        accountSummaryPageObjects = new AccountSummaryPageObjects(page);
        loginPageObjects = new LoginPageObjects(page);
        page.navigate("http://localhost:3000");
        loginPageObjects.successfulLoginToApplication("Admin", "admin123");
        Assert.assertEquals(accountSummaryPageObjects.verifyWelcomeAdminLabel(), "Welcome, Admin!");
        Assert.assertEquals(accountSummaryPageObjects.verifyAccountNumberLabel(), "Account Number");
        Assert.assertEquals(accountSummaryPageObjects.verifyAccountNumberValue(), "ACC-00123456");
        Assert.assertEquals(accountSummaryPageObjects.verifyAvailableBalanceLabel(), "Available Balance");
        Assert.assertEquals(accountSummaryPageObjects.verifyAvailableBalanceValue(), "$5,250.00");
        Assert.assertEquals(accountSummaryPageObjects.verifyTransferMoneyButton(), "Transfer Money");
        Assert.assertEquals(accountSummaryPageObjects.verifyViewTransactionsButton(), "View Transactions");
        Assert.assertEquals(accountSummaryPageObjects.verifyLogoutButton(), "Logout");
        accountSummaryPageObjects.clickOnLogoutButton();
        Assert.assertEquals(loginPageObjects.verifyChildPageHeader(), "Online Banking");
    }

}
