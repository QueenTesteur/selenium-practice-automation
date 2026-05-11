package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

public class searchProductPage {

    private WebDriver driver;

    public searchProductPage (WebDriver driver){
        this.driver = driver;
    }

    //methode pour naviguer vers le site
    public void navigateToUrl() {
        driver.get("https://automationexercise.com/login");
    }

    //cliquer sur products dans le menu
    public void cliqueSurProductMenu(){
        driver.findElement(By.cssSelector("a[href*='/products']")).click();
    }

    //localiser et saisir un element de recherche
    public void saisirUneRecherche() {
        driver.findElement(By.id("search_product")).sendKeys("Dress");
    }
     //cliquer sur le bouton de recherche ou loop
    public void cliqueSearchButton ()  {
        driver.findElement(By.id("submit_search")).click();

        //verifier que la recherche a réussi
        List<WebElement> nomsProduits = driver.findElements(By.cssSelector(".productinfo p"));
        Assert.assertFalse(nomsProduits.isEmpty(), "Aucun résultat trouvé pour la recherche");

        for (WebElement produit : nomsProduits ) {
            String nom = produit.getText().toLowerCase();
            Assert.assertTrue(nom.contains("dress"),  "Produit non pertinent : " + nom);
        }
    }


}
