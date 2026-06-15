package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;

import java.time.Duration;

public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("explicit.wait.seconds")));
    }

    public void navigateLoginPage() {
        driver.get(ConfigReader.get("login.url"));
    }

    public void saisirEmail(String email) {
        driver.findElement(By.cssSelector("[data-qa='login-email']")).sendKeys(email);
    }

    public void saisirMotDePasse(String motDePasse) {
        driver.findElement(By.cssSelector("[data-qa='login-password']")).sendKeys(motDePasse);
    }

    public void cliquerButon() {
        driver.findElement(By.cssSelector("[data-qa='login-button']")).click();
    }

    public String recupererMessageConnexion() {
        return driver.findElement(By.xpath("//a[contains(text(), 'Logged in as')]")).getText();
    }

    public boolean estBoutonLogoutVisible() {
        return driver.findElement(By.cssSelector("a[href='/logout']")).isDisplayed();
    }

    public String recupererMessageErreur() {
        WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("form > p")));
        return errorMessage.getText();
    }

    public String recupererMessageValidationEmail() {
        WebElement emailField = driver.findElement(By.cssSelector("[data-qa='login-email']"));
        return (String) ((JavascriptExecutor) driver).executeScript("return arguments[0].validationMessage;", emailField);
    }

    public void seConnecter(String email, String motDePasse) {
        navigateLoginPage();
        saisirEmail(email);
        saisirMotDePasse(motDePasse);
        cliquerButon();
    }
}
