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
    public void createAccountWithValidCredential () throws InterruptedException {
        driver.navigate().to("https://automationexercise.com/login");

        // saisir le nom
        driver.findElement(By.cssSelector("[data-qa='signup-name']")).sendKeys("Aurore Kyriel");

        //saisir son email
        driver.findElement(By.cssSelector("[data-qa='signup-email']")).sendKeys("lyamelisha12@gmail.com");

        //click signup button
        driver.findElement(By.cssSelector("[data-qa='signup-button']")).click();

        Thread.sleep(5000);  // attend 3 secondes

        //cocher le genre
        driver.findElement(By.id("id_gender2")).click();

        //sasir  le mot de passe
        driver.findElement(By.id("password")).sendKeys("Admin123");

        //verifier que le mot de passe à été saisi
        String motDePasseSaisi = driver.findElement(By.id("password")).getDomProperty("value");
        Assert.assertEquals(motDePasseSaisi, "Admin123", "le mot de passe n'a pas été saisi");

        // select birthday date
        WebElement days = driver.findElement(By.id("days"));
        WebElement months = driver.findElement(By.id("months"));
        WebElement years  = driver.findElement(By.id("years"));

        // select birthday date
        Select selectJour = new Select(days);
        Select selectMois = new Select(months);
        Select selectAnnee = new Select(years);

        selectJour.selectByVisibleText("20");
        String daySelection = selectJour.getFirstSelectedOption().getText();
        Assert.assertEquals(daySelection, "20", "le jour n'est pas sélectionné");

        selectMois.selectByVisibleText("February");
        String moisSelection = selectMois.getFirstSelectedOption().getText();
        Assert.assertEquals(moisSelection, "February", "le Mois n'est pas sélectionné");

        selectAnnee.selectByVisibleText("2009");
        String yearsSelection = selectAnnee.getFirstSelectedOption().getText();
        Assert.assertEquals(yearsSelection, "2009", "l'année n'est pas sélectionné");

        //saisir le prénom
        driver.findElement(By.id("first_name")).sendKeys("Aurore Marie Germaine");
        //saisir le nom
        driver.findElement(By.id("last_name")).sendKeys("Allalé");
        //saisir adress
        driver.findElement(By.id("address1")).sendKeys("Ivory Coast");
        //saisir country
        new Select(driver.findElement(By.id("country"))).selectByVisibleText("Canada");
        //saisir le ville
        driver.findElement(By.id("state")).sendKeys("abidjan");
        //saisir le city
        driver.findElement(By.id("city")).sendKeys("Bingerville");
        //saisir zipcode
        driver.findElement(By.id("zipcode")).sendKeys("123E");
        //sasir mobile phone
        driver.findElement(By.id("mobile_number")).sendKeys("0708092345");
        //cliquer sur le bouton crrer compte
        driver.findElement(By.cssSelector("[data-qa='create-account']")).click();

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
