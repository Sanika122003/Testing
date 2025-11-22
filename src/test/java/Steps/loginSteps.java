package Steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class loginSteps {
    @Given("User is on the Login page")
    public void userIsOnTheLoginPage() {
    }

    @When("User enters valid username")
    public void userEntersValidUsername() {
    }

    @And("User enters invalid password")
    public void userEntersInvalidPassword() {
    }

    @And("User clicks on the Login button")
    public void userClicksOnTheLoginButton() {
    }

    @Then("User should see the error message {string}")
    public void userShouldSeeTheErrorMessage(String arg0) {
    }
}
