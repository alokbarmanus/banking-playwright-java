package com.ui.automation.base;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BaseTest {

    Playwright playwright;
    Browser browser;
    BrowserContext browserContext;
    protected Page page;

    @BeforeClass
    public void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        browserContext = browser.newContext();
        page = browserContext.newPage();
    }

    @AfterClass
    public void teardown() {
        page.close();
        if (browserContext != null)
            browserContext.close();
        if (browser != null)
            browser.close();
        if (playwright != null)
            playwright.close();
    }
}
