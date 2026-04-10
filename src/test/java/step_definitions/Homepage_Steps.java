package step_definitions;

import browser.BrowserManager;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pages.base.BasePage;

public class Homepage_Steps {
    public BrowserManager browserManager;
    private final BasePage basePage;

    public Homepage_Steps(BrowserManager browserManager, BasePage basePage) {
        this.browserManager = browserManager;
        this.basePage = basePage;
    }

    @Given("I navigate to the webdriveruniversity homepage")
    public void i_navigate_to_the_webdriveruniversity_homepage() {
        basePage.navigate("https://www.webdriveruniversity.com/");
    }

    @When("I click on the contact us button")
    public void i_click_on_the_contact_us_button() {
        browserManager.setPage(browserManager.getContext().waitForPage(() -> {
            basePage.waitAndClickByRole("LINK", "CONTACT US Contact Us Form");
        }));

        browserManager.getPage().bringToFront();
    }

    @When("I click on the login portal button")
    public void i_click_on_the_login_portal_button() {
        browserManager.setPage(browserManager.getContext().waitForPage(() -> {
            basePage.waitAndClickByRole("LINK", "LOGIN PORTAL Login Portal");
        }));

        browserManager.getPage().bringToFront();
    }
}
