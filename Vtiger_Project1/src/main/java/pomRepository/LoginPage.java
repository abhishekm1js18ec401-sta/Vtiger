package pomRepository;




import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(name = "user_name")
    private WebElement usernameEdt;

    @FindBy(name = "user_password")
    private WebElement passwordEdt;

    @FindBy(id = "submitButton")
    private WebElement loginBtn;

    // Update this locator after inspecting the actual error message
    @FindBy(css = ".errorMessage")
    private WebElement errorMessage;

    // Enter username
    public void enterUsername(String username) {
        usernameEdt.clear();
        if (username != null && !username.isEmpty()) {
            usernameEdt.sendKeys(username);
        }
    }

    // Enter password
    public void enterPassword(String password) {
        passwordEdt.clear();
        if (password != null && !password.isEmpty()) {
            passwordEdt.sendKeys(password);
        }
    }

    // Click login button
    public void clickLogin() {
        loginBtn.click();
    }

    // Login action
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    // Get error message safely
    public String getErrorMessage() {
        List<WebElement> errors =
            driver.findElements(By.cssSelector(".errorMessage"));

        if (!errors.isEmpty()) {
            return errors.get(0).getText();
        }

        return "";
    }

    // Check whether login page is still displayed
    public boolean isLoginPageDisplayed() {
        return driver.findElements(By.name("user_name")).size() > 0;
    }
}



