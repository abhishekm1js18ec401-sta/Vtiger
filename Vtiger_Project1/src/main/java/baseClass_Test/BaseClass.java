package baseClass_Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import utility_file.FileUtility;

public class BaseClass {

    public WebDriver driver = null;
    public FileUtility fLib = new FileUtility();

    @BeforeSuite
    public void configBS() {
        System.out.println("Report Configuration");
    }

    @BeforeClass
    public void configBC() throws Throwable {

        String BROWSER = fLib.getDataFromPropertiesFile("browser");

        if (BROWSER.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } 
        else if (BROWSER.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } 
        else if (BROWSER.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        }
        else {
            throw new RuntimeException("Invalid browser: " + BROWSER);
        }

        driver.manage().window().maximize();

        String URL = fLib.getDataFromPropertiesFile("url");
        driver.get(URL);
    }


    @BeforeMethod
    public void configBM() throws Throwable {

    String URL = fLib.getDataFromPropertiesFile("url");

    // Reopen login page before every test
    driver.get(URL);

    System.out.println("Login Test Started");
}


    @AfterMethod
    public void configAM() {
        System.out.println("Login Test Completed");
    }

    @AfterClass
    public void configAC() {
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterSuite
    public void configAS() {
        System.out.println("Report Backup");
    }
}
