package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SignUpPage {

    private WebDriver driver;
    private WebDriverWait wait;


    private By nomInput = By.name("nom");
    private By prenomInput = By.name("prenom");
    private By emailInput = By.name("email");
    private By passwordInput = By.name("password");
    private By niveauInput = By.name("niveau");
    private By dateNaissanceInput = By.name("dateNaissance");
    private By submitButton = By.cssSelector("button[type='submit']");
    private By successMessage = By.cssSelector(".success-message");
    private By errorMessage = By.cssSelector(".error-message");

    public SignUpPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    public void openSignUpPage() {
        driver.get("http://localhost:5173/signup");
    }

    public void enterNom(String nom) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nomInput)).sendKeys(nom);
    }

    public void enterPrenom(String prenom) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(prenomInput)).sendKeys(prenom);
    }

    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput)).sendKeys(email);
    }

    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput)).sendKeys(password);
    }

    public void enterNiveau(String niveau) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(niveauInput)).sendKeys(niveau);
    }

    public void enterDateNaissance(String date) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(dateNaissanceInput)).sendKeys(date);
    }

    public void clickSignUpButton() {
        wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
    }

    public String getSuccessMessage() {
        try {
            WebElement msg = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(successMessage)
            );
            return msg.getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    public String getErrorMessage() {
        try {
            WebElement msg = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(errorMessage)
            );
            return msg.getText().trim();
        } catch (Exception e) {
            return "";
        }
    }
}
