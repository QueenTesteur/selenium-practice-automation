package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.LoginPage;
import pages.ProductsPage;
import pages.SignUpPage;

import java.time.Duration;


public class BaseTest {
    protected WebDriver driver;
    protected LoginPage loginPage;
    protected ProductsPage productsPage;
    protected SignUpPage signUpPage;

    @BeforeMethod
    public void setUp() {
        //Initialiser chrome
        driver = new ChromeDriver();

        //Maximiser la fenêtre
        driver.manage().window().maximize();

        //Attente implicite
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
        signUpPage = new SignUpPage(driver);
    }

    @AfterMethod
    public void tearDown() {
        // close navigate
        if(driver != null){
            driver.quit();
        }
    }
}
