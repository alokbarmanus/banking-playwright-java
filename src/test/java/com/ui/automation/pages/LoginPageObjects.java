package com.ui.automation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LoginPageObjects {

    protected Page page;

    Locator header_parent;
    Locator header_child;
    Locator input_username;
    Locator input_password;
    Locator button_login;

    public LoginPageObjects(Page page) {
        this.page = page;

        header_parent = page.locator("#loginPage h1"); // JPMorgan Chase
        header_child = page.locator("#loginPage h3"); // Online Banking
        input_username = page.getByPlaceholder("Username");
        input_password = page.getByPlaceholder("Password");
        button_login = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login"));
    }

    public String verifyParentPageHeader() {
        header_parent.waitFor();
        return header_parent.textContent();
    }

    public String verifyChildPageHeader() {
        header_child.waitFor();
        return header_child.textContent();
    }

    public void enterUsename(String username) {
        input_username.fill(username);
    }

    public void enterPassword(String password) {
        input_password.fill(password);
    }

    public void clickOnLoginButton() {
        button_login.click();
    }

    public void successfulLoginToApplication(String username, String password) {
        input_username.fill(username);
        input_password.fill(password);
        button_login.click();
    }
}
