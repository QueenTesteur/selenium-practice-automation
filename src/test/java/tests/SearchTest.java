package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

import java.util.List;

public class SearchTest extends BaseTest {
    @Test
    public void testSeConnecterAvantRecherche () {
        loginPage.seConnecter("aurore123@gmail.com", "Admin123");
    }
    @Test
    public void testSearchProduct (){
        productsPage.allerSurPageProduits();
        productsPage.searchProduct("Dress");

        List<String> noms = productsPage.getProductNames();
        boolean auMoinsUnContientDress = false;
        for (String nom: noms) {
            if (nom.toLowerCase().contains("dress")) {
                auMoinsUnContientDress = true;
                break;
            }
        }
Assert.assertTrue(auMoinsUnContientDress, "Aucun produit ne contient dress");

    }
}
