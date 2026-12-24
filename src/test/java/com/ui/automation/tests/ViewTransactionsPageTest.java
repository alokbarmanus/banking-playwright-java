package com.ui.automation.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.ui.automation.base.BaseTest;
import com.ui.automation.pages.AccountSummaryPageObjects;
import com.ui.automation.pages.LoginPageObjects;
import com.ui.automation.pages.ViewTransactionsPageObjects;

public class ViewTransactionsPageTest extends BaseTest {

    LoginPageObjects loginPageObjects;
    AccountSummaryPageObjects accountSummaryPageObjects;
    ViewTransactionsPageObjects viewTransactionsPageObjects;

    @Test
    public void verifyTransactionHistoryElements() {
        loginPageObjects = new LoginPageObjects(page);
        accountSummaryPageObjects = new AccountSummaryPageObjects(page);
        viewTransactionsPageObjects = new ViewTransactionsPageObjects(page);
        page.navigate("http://localhost:3000");
        loginPageObjects.successfulLoginToApplication("Admin", "admin123");
        accountSummaryPageObjects.clickOnViewTransactionsButton();
        // Verify page header
        Assert.assertEquals(viewTransactionsPageObjects.verifyPageHeaderTransactionHistory(), "Transaction History");

        // Verify column headers in loop
        List<String> expectedHeaders = List.of("ID", "Type", "Amount", "Date");
        List<String> actualHeaders = viewTransactionsPageObjects.getViewTransactionsTableColumnHeaders();
        for (int i = 0; i < expectedHeaders.size(); i++) {
            Assert.assertEquals(actualHeaders.get(i), expectedHeaders.get(i));
        }

        // Verify row 1
        List<String> expectedRow1 = List.of("TXN001", "Transfer", "$100.00", "2026-12-20");
        List<String> actualRow1 = viewTransactionsPageObjects.getViewTransactionsTableRowData(1);
        for (int i = 0; i < expectedRow1.size(); i++) {
            Assert.assertEquals(actualRow1.get(i), expectedRow1.get(i));
        }

        // Verify row 2
        List<String> expectedRow2 = List.of("TXN002", "Deposit", "$500.00", "2026-12-19");
        List<String> actualRow2 = viewTransactionsPageObjects.getViewTransactionsTableRowData(2);
        for (int i = 0; i < expectedRow2.size(); i++) {
            Assert.assertEquals(actualRow2.get(i), expectedRow2.get(i));
        }
    }
}
