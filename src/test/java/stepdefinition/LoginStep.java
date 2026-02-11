package stepdefinition;

import base.TestBase;
import com.aventstack.extentreports.Status;
import io.cucumber.java.en.*;
import pages.LoginPage;

public class LoginStep extends TestBase {

    private LoginPage loginPage;

    @Given("the user is on the login page")
    public void the_user_is_on_the_login_page() {
        try {
            loginPage = new LoginPage(getDriver());
            loginPage.openLoginPage();
            Hooks.scenarioTest.pass("User opened login page");
        } catch (Exception e) {
            Hooks.scenarioTest.fail("Failed to open login page: " + e.getMessage());
            throw e;
        }
    }

    @When("the user enters an email as {string}")
    public void the_user_enters_an_email_as(String email) {
        try {
            loginPage.enterEmail(email);
            Hooks.scenarioTest.pass("Email entered: " + email);
        } catch (Exception e) {
            Hooks.scenarioTest.fail("Failed entering email: " + e.getMessage());
            throw e;
        }
    }

    @When("the user enters a password as {string}")
    public void the_user_enters_a_password_as(String password) {
        try {
            loginPage.enterPassword(password);
            Hooks.scenarioTest.pass("Password entered");
        } catch (Exception e) {
            Hooks.scenarioTest.fail("Failed entering password: " + e.getMessage());
            throw e;
        }
    }

    @When("clicks on the login button")
    public void clicks_on_the_login_button() {
        try {
            loginPage.clickLoginButton();
            Hooks.scenarioTest.pass("Clicked login button");
        } catch (Exception e) {
            Hooks.scenarioTest.fail("Failed clicking login button: " + e.getMessage());
            throw e;
        }
    }

    @Then("the user should see a success message")
    public void the_user_should_see_a_success_message() {

        String msg = loginPage.getSuccessMessage();

        if (msg == null || msg.isEmpty()) {
            Hooks.scenarioTest.fail("No success message displayed");
            throw new AssertionError("Expected success message but none found");
        }

        Hooks.scenarioTest.pass("Success message displayed: " + msg);
    }

    @Then("the user should see an error message")
    public void the_user_should_see_an_error_message() {

        String error = loginPage.getErrorMessage();

        if (error == null || error.isEmpty()) {
            Hooks.scenarioTest.fail("❌ Aucun message d'erreur affiché !");
            throw new AssertionError("Erreur attendue mais non trouvée.");
        }

        Hooks.scenarioTest.pass("🔔 Message d'erreur détecté : " + error);


        String screenshotPath = TestBase.captureScreenshot("InvalidLogin");
        Hooks.scenarioTest.addScreenCaptureFromPath(screenshotPath);
    }



}
