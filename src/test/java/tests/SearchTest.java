package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;

public class SearchTest extends BaseTest {
    @Test
    public void testSeConnecterAvantRecherche () {
        loginPage.seConnecter("aurore123@gmail.com", "Admin123");
    }
}
