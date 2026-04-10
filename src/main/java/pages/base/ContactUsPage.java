package pages.base;

import browser.BrowserManager;

public class ContactUsPage extends BasePage {
    public ContactUsPage(BrowserManager browserManager) {
        super(browserManager);
    }

    public void typeFirstName(String firstName) {
        getBrowserManager().getPage().getByPlaceholder("First Name").fill(firstName);
    }

    public void typeLastName(String lastName) {
        getBrowserManager().getPage().getByPlaceholder("Last Name").fill(lastName);
    }

    public void enterEmailAddress(String emailAddress) {
        getBrowserManager().getPage().getByPlaceholder("Email Address").fill(emailAddress);
    }

    public void typeComment(String comment) {
        getBrowserManager().getPage().getByPlaceholder("Comments").fill(comment);
    }

    public void clickSubmitButton() {
        waitAndClickBySelector("input[value='SUBMIT']");
    }

    public void verifySuccessfulSubmissionMessage() {
    }

    public void verifyUnsuccessfulSubmissionMessage() {
    }

    public void verifyHeaderText(String message) {
    }
}
