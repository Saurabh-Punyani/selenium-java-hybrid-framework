package pages;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.apache.logging.log4j.LogManager;


public class Login extends BasePage{

    private WebDriver driver;

    private By userName = By.id("username");
    private By password = By.id("password");
    private By loginBtn = By.cssSelector("button[type='submit']");

    private static final Logger log =  LogManager.getLogger(Login.class);

    public Login() {
        super();
    }

    public void login(String user, String pass) {
        log.info("Entering username");
        type(userName,user);
        type(password,pass);
        click(loginBtn);
    }

    public boolean isLoginSuccessful() {
        return getPageTitle().contains("Swag Labs");
    }

    public void enterUsername(String username) {
        log.info("Entering username");
        type(userName, username);
    }
}
