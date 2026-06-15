package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.ConfigReader;

public class LoginTest extends BaseTest {

    @Test
    public void testLoginSuccess() {
        loginPage.seConnecter(ConfigReader.getData("valid.user.email"), ConfigReader.getData("valid.user.password"));
        Assert.assertTrue(loginPage.recupererMessageConnexion().contains("Logged in as"), "Le texte 'Logged in as' n'apparait pas");
        Assert.assertTrue(loginPage.estBoutonLogoutVisible(), "La connexion a échoué");
    }

    @Test
    public void testLoginWithWrongCredentials() {
        loginPage.seConnecter(ConfigReader.getData("valid.user.email"), ConfigReader.getData("invalid.user.password"));
        Assert.assertTrue(loginPage.recupererMessageErreur().contains("Your email or password is incorrect!"));
    }

    @Test
    public void testLoginWithEmptyEmail() {
        loginPage.seConnecter("", ConfigReader.getData("valid.user.password"));
        String validationMessage = loginPage.recupererMessageValidationEmail();
        Assert.assertFalse(validationMessage.isEmpty(), "Aucun message de validation HTML5 n'apparait pour le champ email vide");
    }
}
