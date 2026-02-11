package stepdefinition;

import base.TestBase;
import com.aventstack.extentreports.Status;
import io.cucumber.java.en.*;
import pages.SignUpPage;

public class SignUpStep extends TestBase {

    private SignUpPage signUpPage;

    @Given("the user is on the signup page")
    public void the_user_is_on_the_signup_page() {
        try {
            signUpPage = new SignUpPage(getDriver());
            signUpPage.openSignUpPage();
            Hooks.scenarioTest.log(Status.PASS, "User opened signup page");
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Failed to open signup page: " + e.getMessage());
            throw e;
        }
    }

    @When("the user enters a firstname {string}")
    public void the_user_enters_a_firstname(String nom) {
        try {
            signUpPage.enterNom(nom);
            Hooks.scenarioTest.log(Status.PASS, "Nom entered: " + nom);
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Failed entering nom: " + e.getMessage());
            throw e;
        }
    }

    @When("the user enters a lastname {string}")
    public void the_user_enters_a_lastname(String prenom) {
        try {
            signUpPage.enterPrenom(prenom);
            Hooks.scenarioTest.log(Status.PASS, "Prenom entered: " + prenom);
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Failed entering prenom: " + e.getMessage());
            throw e;
        }
    }

    @When("the user enters a signup email {string}")
    public void the_user_enters_a_signup_email(String email) {
        try {
            signUpPage.enterEmail(email);
            Hooks.scenarioTest.log(Status.PASS, "Email entered: " + email);
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Failed entering email: " + e.getMessage());
            throw e;
        }
    }

    @When("the user enters a signup password {string}")
    public void the_user_enters_a_signup_password(String password) {
        try {
            signUpPage.enterPassword(password);
            Hooks.scenarioTest.log(Status.PASS, "Password entered");
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Failed entering password: " + e.getMessage());
            throw e;
        }
    }

    @When("the user enters a niveau {string}")
    public void the_user_enters_a_niveau(String niveau) {
        try {
            signUpPage.enterNiveau(niveau);
            Hooks.scenarioTest.log(Status.PASS, "Niveau entered: " + niveau);
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Failed entering niveau: " + e.getMessage());
            throw e;
        }
    }

    @When("the user enters a birth date {string}")
    public void the_user_enters_a_birth_date(String date) {
        try {
            signUpPage.enterDateNaissance(date);
            Hooks.scenarioTest.log(Status.PASS, "Date naissance entered: " + date);
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Failed entering date naissance: " + e.getMessage());
            throw e;
        }
    }

    @When("the user clicks on the signup button")
    public void the_user_clicks_on_signup_button() {
        try {
            signUpPage.clickSignUpButton();
            Hooks.scenarioTest.log(Status.PASS, "Clicked signup button");
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Failed to click signup button: " + e.getMessage());
            throw e;
        }
    }

    @Then("a success signup message should appear")
    public void a_success_signup_message_should_appear() {
        try {
            String msg = signUpPage.getSuccessMessage();

            if (msg != null && !msg.isEmpty()) {
                Hooks.scenarioTest.log(Status.PASS, "Success message displayed: " + msg);
            } else {
                Hooks.scenarioTest.log(Status.FAIL, "No success message displayed");
                throw new AssertionError("Expected success message but none displayed");
            }

        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Error retrieving success message: " + e.getMessage());
            throw e;
        }
    }

    @Then("an error signup message should appear")
    public void an_error_signup_message_should_appear() {
        try {
            String error = signUpPage.getErrorMessage();

            if (error == null || error.isEmpty()) {
                Hooks.scenarioTest.fail("❌ Expected an error message but none found");
                throw new AssertionError("Error message expected but not displayed");
            }

            Hooks.scenarioTest.pass("🔔 Error message displayed: " + error);

            // Screenshot
            String screenshotPath = TestBase.captureScreenshot("SignUpError");
            Hooks.scenarioTest.addScreenCaptureFromPath(screenshotPath);

        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Exception during error verification: " + e.getMessage());
            throw e;
        }
    }
}
