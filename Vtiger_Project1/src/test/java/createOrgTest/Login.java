
package createOrgTest;

import org.testng.Assert;
import org.testng.annotations.Test;

import baseClass_Test.BaseClass;
import pomRepository.LoginPage;

public class Login extends BaseClass {

    // LG-01: Valid username and password
    @Test(priority = 1, groups = {"smokeTest", "regressionTest"})
    public void LG_01_ValidLogin() throws Throwable {

        String username = fLib.getDataFromPropertiesFile("username");
        String password = fLib.getDataFromPropertiesFile("password");

        LoginPage lp = new LoginPage(driver);

        lp.login(username, password);

        Assert.assertFalse(
            lp.isLoginPageDisplayed(),
            "Login failed with valid credentials"
        );

        System.out.println("LG-01 Passed: User logged in successfully");
    }

    // LG-02: Invalid username
    @Test(priority = 2, groups = {"regressionTest"})
    public void LG_02_InvalidUsername() throws Throwable {

        String password = fLib.getDataFromPropertiesFile("password");

        LoginPage lp = new LoginPage(driver);

        lp.login("invalid_username", password);

        Assert.assertTrue(
            lp.isLoginPageDisplayed(),
            "User should not log in with invalid username"
        );

        System.out.println("LG-02 Passed: Invalid username rejected");
    }

    // LG-03: Invalid password
    @Test(priority = 3, groups = {"regressionTest"})
    public void LG_03_InvalidPassword() throws Throwable {

        String username = fLib.getDataFromPropertiesFile("username");

        LoginPage lp = new LoginPage(driver);

        lp.login(username, "Invalid@123");

        Assert.assertTrue(
            lp.isLoginPageDisplayed(),
            "User should not log in with invalid password"
        );

        System.out.println("LG-03 Passed: Invalid password rejected");
    }

    // LG-04: Both invalid credentials
    @Test(priority = 4, groups = {"regressionTest"})
    public void LG_04_BothInvalidCredentials() {

        LoginPage lp = new LoginPage(driver);

        lp.login("wrong_username", "wrong_password");

        Assert.assertTrue(
            lp.isLoginPageDisplayed(),
            "User should not log in with invalid credentials"
        );

        System.out.println("LG-04 Passed: Invalid credentials rejected");
    }

    // LG-05: Blank username
    @Test(priority = 5, groups = {"regressionTest"})
    public void LG_05_BlankUsername() throws Throwable {

        String password = fLib.getDataFromPropertiesFile("password");

        LoginPage lp = new LoginPage(driver);

        lp.login("", password);

        Assert.assertTrue(
            lp.isLoginPageDisplayed(),
            "Login should fail when username is blank"
        );

        System.out.println("LG-05 Passed: Blank username rejected");
    }
}

