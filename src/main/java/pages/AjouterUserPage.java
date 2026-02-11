package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AjouterUserPage {

    private WebDriver driver;
    private WebDriverWait wait;


    public AjouterUserPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    public void openAddUserPage() {
        driver.get("http://localhost:5173/admin/utilisateurs/ajouter");


        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("nom")));
    }

    public void enterNom(String nom) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("nom")));
        field.sendKeys(nom);
    }

    public void enterPrenom(String prenom) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("prenom")));
        field.sendKeys(prenom);
    }

    public void enterEmail(String email) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email")));
        field.sendKeys(email);
    }

    public void enterPassword(String password) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("motDePasse")));
        field.sendKeys(password);
    }

    public void selectNiveau(String niveau) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("niveau")));
        field.sendKeys(niveau);
    }

    public void enterDateNaissance(String date) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("dateNaissance")));
        field.sendKeys(date);
    }

    public void selectRole(String role) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("role")));
        field.sendKeys(role);
    }

    public void clickAjouterButton() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(text(), \"Ajouter l'utilisateur\")]")
        ));
        btn.click();
    }


    public String getSuccessMessage() {
        try {
            WebElement msg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".text-green-300")
            ));
            return msg.getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    public String getErrorMessage() {
        try {
            WebElement msg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".text-red-300")
            ));
            return msg.getText().trim();
        } catch (Exception e) {
            return "";
        }
    }
}
