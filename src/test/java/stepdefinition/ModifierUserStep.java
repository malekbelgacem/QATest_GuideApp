package stepdefinition;

import base.TestBase;
import com.aventstack.extentreports.Status;
import io.cucumber.java.en.*;
import pages.ModifierUserPage;

public class ModifierUserStep extends TestBase {

    private ModifierUserPage modifierUserPage;


    @Given("the admin is on the modify user page with id {string}")
    public void the_admin_is_on_the_modify_user_page_with_id(String id) {
        try {
            modifierUserPage = new ModifierUserPage(getDriver());
            modifierUserPage.openModifyUserPage(id);
            Hooks.scenarioTest.log(Status.PASS, "Admin opened modify user page for ID: " + id);
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Failed to open modify user page: " + e.getMessage());
            Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("OpenModifyUserPageError"));
            throw e;
        }
    }



    @When("the admin updates user firstname to {string}")
    public void the_admin_updates_user_firstname_to(String nom) {
        try {
            modifierUserPage.enterNom(nom);
            Hooks.scenarioTest.log(Status.PASS, "Updated firstname: " + nom);
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Failed updating firstname: " + e.getMessage());
            Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("UpdateFirstnameError"));
            throw e;
        }
    }

    @When("the admin updates user lastname to {string}")
    public void the_admin_updates_user_lastname_to(String prenom) {
        try {
            modifierUserPage.enterPrenom(prenom);
            Hooks.scenarioTest.log(Status.PASS, "Updated lastname: " + prenom);
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Failed updating lastname: " + e.getMessage());
            Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("UpdateLastnameError"));
            throw e;
        }
    }

    @When("the admin updates user email to {string}")
    public void the_admin_updates_user_email_to(String email) {
        try {
            modifierUserPage.enterEmail(email);
            Hooks.scenarioTest.log(Status.PASS, "Updated email: " + email);
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Failed updating email: " + e.getMessage());
            Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("UpdateEmailError"));
            throw e;
        }
    }

    @When("the admin updates user password to {string}")
    public void the_admin_updates_user_password_to(String pwd) {
        try {
            modifierUserPage.enterPassword(pwd);
            Hooks.scenarioTest.log(Status.PASS, "Updated password");
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Failed updating password: " + e.getMessage());
            Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("UpdatePasswordError"));
            throw e;
        }
    }

    @When("the admin updates user niveau to {string}")
    public void the_admin_updates_user_niveau_to(String niveau) {
        try {
            modifierUserPage.selectNiveau(niveau);
            Hooks.scenarioTest.log(Status.PASS, "Updated niveau: " + niveau);
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Failed updating niveau: " + e.getMessage());
            Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("UpdateNiveauError"));
            throw e;
        }
    }

    @When("the admin updates user birth date to {string}")
    public void the_admin_updates_user_birth_date_to(String date) {
        try {
            modifierUserPage.enterDateNaissance(date);
            Hooks.scenarioTest.log(Status.PASS, "Updated birth date: " + date);
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Failed updating birth date: " + e.getMessage());
            Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("UpdateBirthDateError"));
            throw e;
        }
    }

    @When("the admin updates user role to {string}")
    public void the_admin_updates_user_role_to(String role) {
        try {
            modifierUserPage.selectRole(role);
            Hooks.scenarioTest.log(Status.PASS, "Updated role: " + role);
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Failed updating role: " + e.getMessage());
            Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("UpdateRoleError"));
            throw e;
        }
    }

    @When("the admin clicks the save modifications button")
    public void the_admin_clicks_the_save_modifications_button() {
        try {
            modifierUserPage.clickUpdateButton();
            Hooks.scenarioTest.log(Status.PASS, "Clicked 'Save Modifications' button");
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Failed clicking save modifications button: " + e.getMessage());
            Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("ClickSaveButtonError"));
            throw e;
        }
    }



    @Then("a success user modify message should appear")
    public void a_success_user_modify_message_should_appear() {
        try {
            String msg = modifierUserPage.getSuccessMessage();

            if (!msg.isEmpty()) {
                Hooks.scenarioTest.log(Status.PASS, "Success message: " + msg);
            } else {
                Hooks.scenarioTest.log(Status.FAIL, "No success message displayed");
                Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("SuccessModifyMessageMissing"));
                throw new AssertionError("Expected success modify message but got none");
            }
        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Error checking success modify message: " + e.getMessage());
            Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("SuccessModifyMessageError"));
            throw e;
        }
    }

    @Then("an error user modify message should appear")
    public void an_error_user_modify_message_should_appear() {
        try {
            String err = modifierUserPage.getErrorMessage();

            if (err == null || err.isEmpty()) {
                Hooks.scenarioTest.log(Status.FAIL, "Expected error modify message but none found");
                Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("ErrorModifyMessageMissing"));
                throw new AssertionError("Expected error message but not displayed");
            }

            Hooks.scenarioTest.log(Status.PASS, "Error modify message displayed: " + err);
            Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("ErrorModifyMessageOK"));

        } catch (Exception e) {
            Hooks.scenarioTest.log(Status.FAIL, "Error checking modify error message: " + e.getMessage());
            Hooks.scenarioTest.addScreenCaptureFromPath(TestBase.captureScreenshot("ErrorModifyMessageCheckFailed"));
            throw e;
        }
    }
}
