package ARYZAP_StepDefs;

import ARYZAP_Pages.SignupPageClass;
import Utilities.BaseClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.ro.Si;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

public class SignupPageStepdef {
//    public SignupPageClass signupPageClass = new SignupPageClass(BaseClass.driver);


//   public SignupPageStepdef() {
//        this.signupPageClass = new SignupPageClass();
//
//    }



//        if (BaseClass.driver == null) {
//            throw new IllegalStateException("BaseClass.driver is NULL. The @Before hook failed to run.");
//        }
//        this.signupPageClass = new SignupPageClass(BaseClass.driver);
//    }

//    SignupPageClass signupPageClass = new SignupPageClass(driver);

    @Given("the user is on the ARYZAP homepage clicks the Create an Account button")
    public void theUserIsOnTheARYZAPHomepageClicksTheCreateAnAccountButton() {
        SignupPageClass.ClickOnCreateAccount();
//        throw new io.cucumber.java.PendingException();
    }

//    @When("the user clicks the Create an Account button")
//    public void the_user_clicks_the_create_an_account_button() throws InterruptedException {
//        String RandomEmail = RandomStringUtils.randomAlphabetic(5);
//        String username = RandomEmail+"@gmail.com";
//       SignupPageClass.EnterEmail(username);
//    }




    @When("the user enters a unique email address on the Sign Up page")
    public void theUserEntersAUniqueEmailAddressOnTheSignUpPage() throws InterruptedException {
        String RandomEmail = RandomStringUtils.randomAlphabetic(5);
        String username = RandomEmail+"@gmail.com";
       SignupPageClass.EnterEmail(username);
    }

    @And("the user enters a valid password into the password field")
    public void theUserEntersAValidPasswordIntoThePasswordField() throws InterruptedException {
        SignupPageClass.EnterSetPassword("SecureP@ss123");
    }

    @And("the user selects the age and gender")
    public void theUserSelectsTheAgeAndGender() {
        SignupPageClass.selectGndrandage();
    }

    @And("the user selects the genere")
    public void theUserSelectsTheGenere() throws InterruptedException {
        SignupPageClass.selectgenere();
    }

    @Then("Play a video from the currnet page")
    public void playAVideoFromTheCurrnetPage() throws InterruptedException {
        SignupPageClass.playvideo();
    }
//
//    @And("the user enters the same password {string} into the confirm password field")
//    public void theUserEntersTheSamePasswordIntoTheConfirmPasswordField(String arg0) {
//    }
//
//    @Then("the user should be successfully registered")
//    public void theUserShouldBeSuccessfullyRegistered() {
//    }
//
//    @And("the user should be redirected to the Home Dashboard")
//    public void theUserShouldBeRedirectedToTheHomeDashboard() {
//    }
}
