package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class SignUpPage {

    private WebDriver driver;

    public SignUpPage (WebDriver driver){
        this.driver = driver;
    }

    public void navigateSignUpPage(){
        driver.get("https://automationexercise.com/login");
    }

    // methode pour cliquer sur le bouton signup du menu principal
    public void clickSignUpButon (){
        driver.findElement(By.cssSelector("a[href='/login']")).click();
    }
    //methode pour saisir le nom
    public void enterName (String name){
        driver.findElement(By.cssSelector("[data-qa='signup-name']")).sendKeys(name);
    }
    //methode pour saisir email
    public void enterEmail (String email) {
        driver.findElement(By.cssSelector("[data-qa='signup-email']")).sendKeys(email);
    }
    //methode pour cliquer sur le bouton signup
    public void clickSignUp(){
        driver.findElement(By.cssSelector("[data-qa='signup-button']")).click();
    }
    //methode pour cocher le genre
    public void cocherMr(){
        driver.findElement(By.id("id_gender1")).click();
    }
    //methode pour cocher Mrs
    public void cocherMrs(){
        driver.findElement(By.id("id_gender2")).click();
    }
    //methode pour saisir le mot de passe
    public void enterPassword(String motDePasse){
        driver.findElement(By.id("password")).sendKeys(motDePasse);
    }
    //methode pour selectionner la date
    public void selectionneBirthdayDate(String jour, String mois, String year){
        Select selectJour = new Select(driver.findElement(By.id("days")));
        Select selectMois = new Select(driver.findElement(By.id("months")));
        Select selectYear = new Select(driver.findElement(By.id("years")));

        selectJour.selectByVisibleText(jour);
        selectMois.selectByVisibleText(mois);
        selectYear.selectByVisibleText(year);
    }
    //methode pour saisir le prenom
    public void enterFirstName(String prenom){
        driver.findElement(By.id("first_name")).sendKeys(prenom);
    }
    public void enterLastName(String nom){
        driver.findElement(By.id("last_name")).sendKeys(nom);
    }
    public void enterCompany(String company){
        driver.findElement(By.id("company")).sendKeys(company);
    }
    public void enterAdress(String adress){
        driver.findElement(By.id("address1")).sendKeys(adress);
    }
    public void enterCountry(String country){
        Select selectCountry = new Select(driver.findElement(By.id("country")));
        selectCountry.selectByVisibleText(country);
    }
    public void enterState(String state){
        driver.findElement(By.id("state")).sendKeys(state);
    }
    public void enterCity(String city){
        driver.findElement(By.id("city")).sendKeys(city);
    }
    public void enterZipCode(String zipcode){
        driver.findElement(By.id("zipcode")).sendKeys(zipcode);
    }
    public void enterMobileNumber(String phone){
        driver.findElement(By.id("mobile_number")).sendKeys(phone);
    }
    public void clickCreateAccount(){
        driver.findElement(By.cssSelector("[data-qa='create-account']")).click();
    }
    public void saisirInfoInitial(String name, String email){
        enterName(name);
        enterEmail(email);
        clickSignUp();
    }
    public void remplirInfoCompte(String genre, String motDePasse, String jour, String mois, String year){
        if (genre.equals("Mr")) {
            cocherMr();
        } else{
            cocherMrs();
        }
        enterPassword(motDePasse);
        selectionneBirthdayDate(jour,mois,year);
    }
    public void remplirAdress(String prenom, String nom, String company, String adress,
                              String country, String state, String city, String zipcode, String phone){
        enterFirstName(prenom);
        enterLastName(nom);
        enterCompany(company);
        enterAdress(adress);
        enterCountry(country);
        enterState(state);
        enterCity(city);
        enterZipCode(zipcode);
        enterMobileNumber(phone);
        clickCreateAccount();
    }

}
