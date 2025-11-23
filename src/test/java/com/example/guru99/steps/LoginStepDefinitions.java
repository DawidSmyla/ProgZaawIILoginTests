package com.example.guru99.steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginStepDefinitions {

    private WebDriver driver;

    /**
     * Adres testowanej aplikacji (strona logowania Guru99 Bank) oraz wygenerowane dane dostępowe.
     */
    private static final String BASE_URL = "https://demo.guru99.com/V4/";
    private static final String VALID_USER_ID = "mngr647397 ";
    private static final String VALID_PASSWORD = "hanYpYj";

    @Before
    public void setUp() {

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.manage().window().maximize();
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("Użytkownik znajduje się na stronie logowania Guru99 Bank")
    public void użytkownik_znajduje_się_na_stronie_logowania_guru99_bank() {
        driver.get(BASE_URL);
    }


    @When("Wprowadza poprawną nazwę użytkownika i hasło")
    public void wprowadza_poprawną_nazwę_użytkownika_i_hasło() {
        driver.findElement(By.name("uid")).sendKeys(VALID_USER_ID);
        driver.findElement(By.name("password")).sendKeys(VALID_PASSWORD);
    }


    @When("Wprowadza poprawną nazwę użytkownika i niepoprawne hasło")
    public void wprowadza_poprawną_nazwę_użytkownika_i_niepoprawne_hasło() {
        driver.findElement(By.name("uid")).sendKeys(VALID_USER_ID);
        driver.findElement(By.name("password")).sendKeys(VALID_PASSWORD + "1");
    }


    @And("Naciska przycisk \"LOGIN\"")
    public void naciska_przycisk_login() {
        driver.findElement(By.name("btnLogin")).click();
    }

    @Then("Zostaje przekierowany na stronę główną banku")
    public void zostaje_przekierowany_na_stronę_główną_banku() {

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        String managerIdText = driver
                .findElement(By.xpath("//td[contains(text(),'Manger Id')]"))
                .getText();

        Assert.assertTrue(
                managerIdText.contains("Manger Id"),
                "Nie znaleziono tekstu 'Manger Id' po logowaniu. Aktualny tekst: " + managerIdText
        );
    }


    @And("Widzimy nagłówek \"Manger Id\"")
    public void widzimy_nagłówek_manger_id() {
        String managerIdText = driver.findElement(By.xpath("//td[contains(text(),'Manger Id')]")).getText();
        Assert.assertTrue(managerIdText.contains("Manger Id"),
                "Nie znaleziono tekstu 'Manger Id' na stronie. Aktualny tekst: " + managerIdText);
    }

    @Then("Widzi komunikat alertu \"User or Password is not valid\"")
    public void widzi_komunikat_alertu_user_or_password_is_not_valid() {

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());

            String alertText = alert.getText();
            Assert.assertEquals(
                    alertText,
                    "User or Password is not valid",
                    "Komunikat alertu jest inny niż oczekiwano. Aktualny tekst: " + alertText
            );

            alert.accept();
        } catch (TimeoutException | NoAlertPresentException e) {

            String pageSource = driver.getPageSource();
            Assert.assertTrue(
                    pageSource.contains("User or Password is not valid"),
                    "Nie znaleziono alertu ani komunikatu 'User or Password is not valid' w treści strony."
            );
        }
    }

}