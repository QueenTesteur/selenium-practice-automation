package tests;

import base.BaseTest;
import org.testng.annotations.Test;

public class CarteTest extends BaseTest{

    @Test
    public void testAjouterUnProduitAuPanier(){
        productsPage.allerSurPageProduits();
        cartePage.ajouterProduitParIndex(2);
        cartePage.voirLePanier();
    }
}
