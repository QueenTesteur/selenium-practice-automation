package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;

import java.time.Duration;
import java.util.List;

public class CartePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public CartePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("explicit.wait.seconds")));
    }

    public void ajouterProduitParIndex(int index) {
        driver.get(ConfigReader.get("products.url"));
        List<WebElement> boutons = driver.findElements(By.cssSelector(".productinfo a.add-to-cart"));
        WebElement bouton = boutons.get(index);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bouton);
        wait.until(ExpectedConditions.elementToBeClickable(bouton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("cartModal")));
    }

    public void continuerShopping() {
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".btn-success.close-modal"))).click();
    }

    public void voirLePanier() {
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#cartModal a[href='/view_cart']"))).click();
    }
}
