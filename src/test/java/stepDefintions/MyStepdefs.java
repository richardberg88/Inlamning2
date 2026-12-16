package stepDefintions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MyStepdefs {
    private WebDriver driver;
    @Given("I am on the webpage")
    public void iAmOnTheWebpage() {
        driver = new ChromeDriver();
        driver.get("file:///C:/Users/richa/Downloads/Register/Register.html");



        System.out.println("HEJ");
    }



    @Given("I have filled in all the information")
    public void iHaveFilledInAllTheInformation() {
        WebElement element = driver.findElement(By.id("dp"));
        element.sendKeys("01/12/2001");

        WebElement forename = driver.findElement(By.name("Forename"));
        forename.sendKeys("Richard");

        WebElement surname = driver.findElement(By.id("member_lastname"));
        surname.sendKeys("Berg");

       //  WebElement Email =

    }



    @When("I click on the registration button")
    public void iClickOnTheRegistrationButton() {
    }

    @Then("Iam registrerd")
    public void iamRegistrerd() {
    }
}
