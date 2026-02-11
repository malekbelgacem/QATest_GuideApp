package stepdefinition;

import base.TestBase;
import com.aventstack.extentreports.Status;
import io.cucumber.java.en.*;
import pages.AjouterUserPage;

public class AjouterUserStep extends TestBase {

    private AjouterUserPage ajouterUserPage;

    @Given("the admin is on the add user page")
    public void the_admin_is_on_the_add_user_page() {
        try {
            ajouterUserPage = new AjouterUserPage(getDriver());
            ajouterUserPage.openAddUserPage();
            Hooks.scenarioTest.log(Status.PASS, "Admin opened add user page");
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Failed to open add user page: " + e.getMessage());
            Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("OpenAddUserPageError"));
            throw e;
        }
    }

    @When("the admin enters user firstname {string}")
    public void the_admin_enters_user_firstname(String nom) {
        try {
            ajouterUserPage.enterNom(nom);
            Hooks.scenarioTest.log(Status.PASS, "Entered firstname: " + nom);
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Failed entering firstname: " + e.getMessage());
            Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("EnterFirstnameError"));
            throw e;
        }
    }

    @When("the admin enters user lastname {string}")
    public void the_admin_enters_user_lastname(String prenom) {
        try {
            ajouterUserPage.enterPrenom(prenom);
            Hooks.scenarioTest.log(Status.PASS, "Entered lastname: " + prenom);
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Failed entering lastname: " + e.getMessage());
            Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("EnterLastnameError"));
            throw e;
        }
    }

    @When("the admin enters user email {string}")
    public void the_admin_enters_user_email(String email) {
        try {
            ajouterUserPage.enterEmail(email);
            Hooks.scenarioTest.log(Status.PASS, "Entered email: " + email);
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Failed entering email: " + e.getMessage());
            Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("EnterEmailError"));
            throw e;
        }
    }

    @When("the admin enters user password {string}")
    public void the_admin_enters_user_password(String pwd) {
        try {
            ajouterUserPage.enterPassword(pwd);
            Hooks.scenarioTest.log(Status.PASS, "Entered password");
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Failed entering password: " + e.getMessage());
            Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("EnterPasswordError"));
            throw e;
        }
    }

    @When("the admin selects user niveau {string}")
    public void the_admin_selects_user_niveau(String niveau) {
        try {
            ajouterUserPage.selectNiveau(niveau);
            Hooks.scenarioTest.log(Status.PASS, "Selected niveau: " + niveau);
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Failed selecting niveau: " + e.getMessage());
            Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("SelectNiveauError"));
            throw e;
        }
    }

    @When("the admin enters user birth date {string}")
    public void the_admin_enters_user_birth_date(String date) {
        try {
            ajouterUserPage.enterDateNaissance(date);
            Hooks.scenarioTest.log(Status.PASS, "Entered birth date: " + date);
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Failed entering birth date: " + e.getMessage());
            Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("EnterBirthDateError"));
            throw e;
        }
    }

    @When("the admin selects user role {string}")
    public void the_admin_selects_user_role(String role) {
        try {
            ajouterUserPage.selectRole(role);
            Hooks.scenarioTest.log(Status.PASS, "Selected role: " + role);
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Failed selecting role: " + e.getMessage());
            Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("SelectRoleError"));
            throw e;
        }
    }

    @When("the admin clicks the add user button")
    public void the_admin_clicks_the_add_user_button() {
        try {
            ajouterUserPage.clickAjouterButton();
            Hooks.scenarioTest.log(Status.PASS, "Clicked 'Add User' button");
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Failed clicking add user button: " + e.getMessage());
            Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("ClickAddUserButtonError"));
            throw e;
        }
    }

    @Then("a success user added message should appear")
    public void a_success_user_added_message_should_appear() {
        try {
            String msg = ajouterUserPage.getSuccessMessage();

            if (!msg.isEmpty()) {
                Hooks.scenarioTest.log(Status.PASS, "Success message: " + msg);
            } else {
                Hooks.scenarioTest.log(Status.FAIL, "No success message displayed");
                Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("SuccessMessageMissing"));
                throw new AssertionError("Expected success message but got none");
            }
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Error checking success message: " + e.getMessage());
            Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("SuccessMessageError"));
            throw e;
        }
    }

    @Then("an error user added message should appear")
    public void an_error_user_added_message_should_appear() {
        try {
            String err = ajouterUserPage.getErrorMessage();

            if (err == null || err.isEmpty()) {
                Hooks.scenarioTest.log(Status.FAIL, "Expected error message but none found");
                Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("ErrorMessageMissing"));
                throw new AssertionError("Expected error message but not displayed");
            }

            Hooks.scenarioTest.log(Status.PASS, "Error message displayed: " + err);
            Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("ErrorMessageOK"));

        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Error checking error message: " + e.getMessage());
            Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("ErrorMessageCheckFailed"));
            throw e;
        }
    }
}
