package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.ConfigReader;

import java.util.List;

public class SearchTest extends BaseTest {

    @Test
    public void testSearchProduct() {
        String keyword = ConfigReader.getData("search.keyword");
        productsPage.allerSurPageProduits();
        productsPage.searchProduct(keyword);

        List<String> noms = productsPage.getProductNames();
        boolean auMoinsUnContient = noms.stream()
                .anyMatch(nom -> nom.toLowerCase().contains(keyword.toLowerCase()));
        Assert.assertTrue(auMoinsUnContient, "Aucun produit ne contient : " + keyword);
    }
}
