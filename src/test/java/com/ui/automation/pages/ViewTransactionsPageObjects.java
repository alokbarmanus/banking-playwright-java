package com.ui.automation.pages;

import java.util.List;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class ViewTransactionsPageObjects {

    Page page;
    Locator header_TransactionHistory;
    Locator table_Headers;
    Locator table_Rows;

    public ViewTransactionsPageObjects(Page page) {
        this.page = page;
        header_TransactionHistory = page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions().setName("Transaction History"));
        table_Headers = page.getByRole(AriaRole.COLUMNHEADER);
        table_Rows = page.getByRole(AriaRole.ROW);
    }

    public String verifyPageHeaderTransactionHistory() {
        header_TransactionHistory.waitFor();
        return header_TransactionHistory.textContent();
    }

    public List<String> getViewTransactionsTableColumnHeaders() {
        return table_Headers.allTextContents();
    }

    public List<String> getViewTransactionsTableRowData(int rowIndex) {
        return table_Rows.nth(rowIndex).getByRole(AriaRole.CELL).allTextContents();
    }
}
