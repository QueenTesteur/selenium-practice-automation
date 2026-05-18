package tests;

import base.BaseTest;
import org.checkerframework.checker.units.qual.A;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SignUpTest extends BaseTest {

    //create account step 1
    @Test
        public void inscriptionUtilisateurValide(){
        signUpPage.navigateSignUpPage();
        signUpPage.saisirInfoInitial("edouard Melvin", "edouardo@gmail.com");
        signUpPage.remplirInfoCompte("Mr","Admin123", "20","October","1988");
        signUpPage.remplirAdress("Ruth","Tiama","DSG","Bingerville","Canada","Abidjan","cité verte","123FR","0987654323");

        String messageSuccess = driver.findElement(By.cssSelector("[data-qa='account-created']")).getText();
        Assert.assertEquals(messageSuccess, "ACCOUNT CREATED!", "le compte n'a pas été créé");
    }


    @Test
    public void createAccountWithEmailExistant () throws InterruptedException {
        driver.navigate().to("https://automationexercise.com/login");

        // saisir le nom
        driver.findElement(By.cssSelector("[data-qa='signup-name']")).sendKeys("Aurore Kyriel");

        //saisir son email
        driver.findElement(By.cssSelector("[data-qa='signup-email']")).sendKeys("lyamelisha12@gmail.com");

        //click signup button
        driver.findElement(By.cssSelector("[data-qa='signup-button']")).click();

        Thread.sleep(3000);  // attend 3 secondes
        String errorMessage = driver.findElement(By.cssSelector("form[action='/signup'] p")).getText();
        Assert.assertEquals(errorMessage, "Email Address already exist!", "email deja existant");
    }

}
