package stepDefintions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class MyStepdefs {
    private WebDriver driver;

    @Given("I am on the webpage")
    public void iAmOnTheWebpage() {
        driver = new ChromeDriver();
        driver.get("file:///C:/Users/richa/Downloads/Register/Register.html");
        System.out.println("HEJ");
    }

    @Given("I have entered birthday and firstname")
    public void iHaveEnteredBirthdayAndFirstname() {
        WebElement element = driver.findElement(By.id("dp"));
        element.sendKeys("01/12/2001");

        WebElement forename = driver.findElement(By.name("Forename"));
        forename.sendKeys("Richard");
    }

    @Given("I have entered lastname")
    public void iHaveEnteredLastname() {
        WebElement surname = driver.findElement(By.id("member_lastname"));
        surname.sendKeys("Berg");
    }

    @Given("I have filled in all the information")
    public void iHaveFilledInAllTheInformation() {
        WebElement email = driver.findElement(By.id("member_emailaddress"));
        email.sendKeys("Richardberg808@gmail.com");

        WebElement confirm = driver.findElement(By.id("member_confirmemailaddress"));
        confirm.sendKeys("Richardberg808@gmail.com");

        WebElement password = driver.findElement(By.id("signupunlicenced_password"));
        password.sendKeys("Password123");

        WebElement retype = driver.findElement(By.id("signupunlicenced_confirmpassword"));
        retype.sendKeys("Password123");

        driver.findElement(By.cssSelector("label[for='signup_basketballrole_19']")).click();
        driver.findElement(By.cssSelector("label[for='sign_up_25']")).click();
        driver.findElement(By.cssSelector("label[for='sign_up_26']")).click();
        driver.findElement(By.cssSelector("label[for='fanmembersignup_agreetocodeofethicsandconduct']")).click();
    }

    @Given("I have filled in all the information with mismatched passwords")
    public void iHaveFilledInAllTheInformationWithMismatchedPasswords() {
        WebElement email = driver.findElement(By.id("member_emailaddress"));
        email.sendKeys("Richardberg808@gmail.com");

        WebElement confirm = driver.findElement(By.id("member_confirmemailaddress"));
        confirm.sendKeys("Richardberg808@gmail.com");

        WebElement password = driver.findElement(By.id("signupunlicenced_password"));
        password.sendKeys("Password123");

        WebElement retype = driver.findElement(By.id("signupunlicenced_confirmpassword"));
        retype.sendKeys("Password999");

        driver.findElement(By.cssSelector("label[for='signup_basketballrole_19']")).click();
        driver.findElement(By.cssSelector("label[for='sign_up_25']")).click();
        driver.findElement(By.cssSelector("label[for='sign_up_26']")).click();
        driver.findElement(By.cssSelector("label[for='fanmembersignup_agreetocodeofethicsandconduct']")).click();
    }

    @Given("I do not accept Terms and Conditions")
    public void iDoNotAcceptTermsAndConditions() {
        driver.findElement(By.cssSelector("label[for='sign_up_25']")).click();
    }

    @When("I click on the registration button")
    public void iClickOnTheRegistrationButton() {
        driver.findElement(By.name("join")).click();
    }

    @Then("Iam registered")
    public void iamRegistered() {
        String actualText = driver.findElement(By.tagName("h2")).getText();
        String expectedText = "THANK YOU FOR CREATING AN ACCOUNT WITH BASKETBALL ENGLAND";
        assertEquals(expectedText, actualText);
        System.out.println(actualText);
    }

    @Then("I am not registered without lastname")
    public void iAmNotRegisteredWithoutLastname() {
        assertFalse(driver.getCurrentUrl().contains("Success.html"), "Ska inte registreras utan efternamn");
    }

    @Then("I should see an error message about mismatched passwords")
    public void iShouldSeeAnErrorMessageAboutMismatchedPasswords() {
        assertFalse(driver.getCurrentUrl().contains("Success.html"), "Ska inte registreras vid olika lösenord");
    }

    @Then("I should not be registered")
    public void iShouldNotBeRegistered() {
        assertFalse(driver.getCurrentUrl().contains("Success.html"), "Ska inte registreras utan Terms and Conditions");
    }

    @Then("Iam registered")
    public void iamRegistrered() {
    }
}