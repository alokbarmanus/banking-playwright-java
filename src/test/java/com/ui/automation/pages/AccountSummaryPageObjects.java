package com.ui.automation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class AccountSummaryPageObjects {

    protected Page page;
    Locator header_welcome;
    Locator label_AccountNumber;
    Locator value_AccountNumber;
    Locator label_AvailableBalance;
    Locator value_AvailableBalance;
    Locator button_TransferMoney;
    Locator button_ViewTransaction;
    Locator button_Logout;

    public AccountSummaryPageObjects(Page page) {
        this.page = page;

        header_welcome = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Welcome, Admin!"));
        label_AccountNumber = page.getByText("Account Number");
        value_AccountNumber = page.locator("#accountNumber");
        label_AvailableBalance = page.getByText("Available Balance");
        value_AvailableBalance = page.locator("#accountBalance");
        button_TransferMoney = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Transfer Money"));
        button_ViewTransaction = page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("View Transactions"));
        button_Logout = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Logout"));
    }

    public String verifyWelcomeAdminLabel() {
        header_welcome.waitFor();
        return header_welcome.textContent();
    }

    public String verifyAccountNumberLabel() {
        return label_AccountNumber.textContent();
    }

    public String verifyAccountNumberValue() {
        value_AccountNumber.waitFor();
        return value_AccountNumber.textContent();
    }

    public String verifyAvailableBalanceLabel() {
        return label_AvailableBalance.textContent();
    }

    public String verifyAvailableBalanceValue() {
        return value_AvailableBalance.textContent();
    }

    public String verifyTransferMoneyButton() {
        return button_TransferMoney.textContent();
    }

    public String verifyViewTransactionsButton() {
        return button_ViewTransaction.textContent();
    }

    public String verifyLogoutButton() {
        return button_Logout.textContent();
    }

    public void clickOnTransferMoneyButton() {
        button_TransferMoney.click();
    }

    public void clickOnViewTransactionsButton() {
        button_ViewTransaction.click();
    }

    public void clickOnLogoutButton() {
        button_Logout.click();
    }
}
