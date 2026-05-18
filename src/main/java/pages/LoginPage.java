package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    // Le driver qui va contrôler le navigateur
    private WebDriver driver;

    // Constructeur : reçoit le driver depuis le test
    public LoginPage (WebDriver driver) {
        this.driver =  driver;
    }

    // Méthode pour aller sur la page de login
    public void navigateLoginPage () {
        driver.get("https://automationexercise.com/login");
    }

    // Méthode pour saisir l'email de login
    public void saisirEmail(String email) {
        driver.findElement(By.cssSelector("[data-qa='login-email']"))
                .sendKeys(email);
    }

    // Méthode pour saisir le mot de passe
    public void saisirMotDePasse(String motDePasse) {
        driver.findElement(By.cssSelector("[data-qa='login-password']"))
                .sendKeys(motDePasse);
    }


    // Méthode pour cliquer sur le bouton login
    public void cliquerButon() {
        driver.findElement(By.cssSelector("[data-qa='login-button']"))
                .click();
    }

    // Assertions
    public String recupererMessageConnexion () {
        return driver.findElement(By.xpath("//a[contains(text(), 'Logged in as')]")).getText();
    }

    public boolean estBoutonLogoutVisible(){
        return driver.findElement(By.cssSelector("a[href='/logout']")).isDisplayed();
    }

    public String recupererMessageErreur(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("form > p")));
        return  errorMessage.getText();
    }

    public String recupererMessageValidationEmail () {
        WebElement emailField = driver.findElement(By.cssSelector("[data-qa='login-email']"));
        return (String) ((JavascriptExecutor) driver).executeScript("return arguments[0].validationMessage;", emailField);
    }

    // Méthode "tout-en-un" qui fait tout d'un coup
    public void seConnecter(String email, String motDePasse) {
        navigateLoginPage();
        saisirEmail(email);
        saisirMotDePasse(motDePasse);
        cliquerButon();
    }
}
