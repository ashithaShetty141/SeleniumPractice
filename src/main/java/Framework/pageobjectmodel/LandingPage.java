package Framework.pageobjectmodel;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Framework.base.AbstractComponent;

public class LandingPage extends AbstractComponent {

    WebDriver driver;

    // Constructor
    public LandingPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    public void goTo() {
        driver.get("https://rahulshettyacademy.com/client/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userEmail")));
    }

    // PageFactory locators
    @FindBy(id = "userEmail")
    WebElement userEmail;

    @FindBy(id = "userPassword")
    WebElement userPassword;

    @FindBy(id = "login")
    WebElement submit;

    // Actions
    public void loginApplication (String email, String password) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait until email field is visible
        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userEmail")));
        emailField.sendKeys(email);

        // Wait until password field is visible
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userPassword")));
        passwordField.sendKeys(password);

        // Wait until login button is clickable
        WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("login")));
        loginBtn.click();
    }
}
