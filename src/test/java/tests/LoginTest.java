package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

import java.time.Duration;

import static org.testng.Assert.assertTrue;

public class LoginTest extends BaseTest {

    // Correct login and password
    @Test
    public void testLoginSuccess() {
        //Se connecter
        loginPage.seConnecter("aurore123@gmail.com", "Admin123");
        // Check that the user is logged in
       String messageConnexion = loginPage.recupererMessageConnexion();
       Assert.assertTrue(messageConnexion.contains("Logged in as"), "Le texte 'Logged in as' n'apparait pas");

       Assert.assertTrue(loginPage.estBoutonLogoutVisible(), "la connexion a échouée");
    }

    // ❌ wrong or bad login or password credentials
    @Test
    public void testLoginWithWrongCredentials () {

        loginPage.seConnecter("aurore123@gmail.com", "Admin123R");
        //Assertion
        String messageErreur = loginPage.recupererMessageErreur();
        Assert.assertTrue(messageErreur.contains("Your email or password is incorrect!"));

    }

    // test avec champs vide
    @Test
    public void testLoginWithEmptyEmail() throws InterruptedException {
        loginPage.seConnecter("", "Admin123");

        // ✅ Sleep de 3 secondes pour observer le message
        Thread.sleep(3000);

        // ✅ ASSERTION : Récupérer le message de validation HTML5 via JavaScript
        String validationMessage = loginPage.recupererMessageValidationEmail();
        Assert.assertFalse(validationMessage.isEmpty(), "Aucun message de validation HTML5 n'apparait pour le champ email vide");

    }
}
