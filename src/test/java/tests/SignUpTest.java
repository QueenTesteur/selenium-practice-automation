package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.ConfigReader;

public class SignUpTest extends BaseTest {

    @Test(priority = 2)
    public void inscriptionUtilisateurValide() {
        signUpPage.navigateSignUpPage();
        signUpPage.clickSignUpButon();
        signUpPage.saisirInfoInitial(
                ConfigReader.getData("signup.name"),
                ConfigReader.getData("signup.email")
        );
        signUpPage.remplirInfoCompte(
                ConfigReader.getData("signup.genre"),
                ConfigReader.getData("signup.password"),
                ConfigReader.getData("signup.day"),
                ConfigReader.getData("signup.month"),
                ConfigReader.getData("signup.year")
        );
        signUpPage.remplirAdress(
                ConfigReader.getData("signup.firstname"),
                ConfigReader.getData("signup.lastname"),
                ConfigReader.getData("signup.company"),
                ConfigReader.getData("signup.address"),
                ConfigReader.getData("signup.country"),
                ConfigReader.getData("signup.state"),
                ConfigReader.getData("signup.city"),
                ConfigReader.getData("signup.zipcode"),
                ConfigReader.getData("signup.phone")
        );
        Assert.assertEquals(signUpPage.getAccountCreatedMessage(), "ACCOUNT CREATED!", "Le compte n'a pas été créé");
    }

    @Test(priority = 1)
    public void createAccountWithEmailExistant() {
        signUpPage.navigateSignUpPage();
        signUpPage.clickSignUpButon();
        signUpPage.saisirInfoInitial(
                ConfigReader.getData("signup.name"),
                ConfigReader.getData("existing.user.email")
        );
        Assert.assertEquals(signUpPage.getSignUpErrorMessage(), "Email Address already exist!", "Email déjà existant");
    }
}
