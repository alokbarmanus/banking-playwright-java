package com.ui.automation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class TransferMoneyPageObjects {
    protected Page page;
    Locator header_TransferMoney;
    Locator input_ToAccountNumber;
    Locator input_Amount;
    Locator button_SubmitTransfer;
    Locator button_Back;
    Locator message_TransferSuccessful;
    Locator message_TransferError;

    public TransferMoneyPageObjects(Page page) {
        this.page = page;
        header_TransferMoney = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Transfer Money"));
        input_ToAccountNumber = page.getByPlaceholder("To Account Number");
        input_Amount = page.getByPlaceholder("Amount");
        button_SubmitTransfer = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit Transfer"));
        button_Back = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Back"));
        message_TransferSuccessful = page.getByText("Transfer successful!");
        message_TransferError = page.getByText("Insufficient funds.");
    }

    public String verifyTransferMoneyPageHeader() {
        header_TransferMoney.waitFor();
        return header_TransferMoney.textContent();
    }

    public void enterToAccountNumber(String toAccountNumber) {
        input_ToAccountNumber.fill(toAccountNumber);
    }

    public void enterToAmount(String amount) {
        input_Amount.fill(amount);
    }

    public String verifySubmitTransferButton() {
        return button_SubmitTransfer.textContent();
    }

    public String verifyBackButton() {
        return button_Back.textContent();
    }

    public void clickOnSubmitTransferButton() {
        button_SubmitTransfer.click();
    }

    public String verifyTransferSuccessfulMessage() {
        message_TransferSuccessful.waitFor();
        return message_TransferSuccessful.textContent();
    }
}
