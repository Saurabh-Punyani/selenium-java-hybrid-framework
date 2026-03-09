package test;

import BaseTest.BaseTest;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;
import pages.Login;

public class loginTest extends BaseTest{
        Assertion assertion = new Assertion();

        @Test
        public void validLoginTest() {
            Login loginPage = new Login();
            loginPage.login("tomsmith", "SuperSecretPassword!");
            getDriver().getCurrentUrl().contains("/secure");
            assertion.assertFalse(getDriver().getCurrentUrl().contains("/secure"));
        }
    }


