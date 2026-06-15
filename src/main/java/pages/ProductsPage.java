package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.ConfigReader;

import java.util.ArrayList;
import java.util.List;

public class ProductsPage {

    private final WebDriver driver;

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void allerSurPageProduits() {
        driver.get(ConfigReader.get("products.url"));
    }

    public void searchProduct(String motCle) {
        driver.findElement(By.id("search_product")).sendKeys(motCle);
        driver.findElement(By.id("submit_search")).click();
    }

    public List<String> getProductNames() {
        List<WebElement> elements = driver.findElements(By.cssSelector(".productinfo p"));
        List<String> noms = new ArrayList<>();
        for (WebElement element : elements) {
            noms.add(element.getText());
        }
        return noms;
    }
}
