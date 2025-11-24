package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;

public class MainStep1 {
    @Given("User is on NetBanking landing page")
    public void user_is_on_netbanking_landing_page() {
        // Write your code here
        System.out.println("111");
    }

   // @When("User login into application with {string} and password {string}")
   // public void user_login_into_application_with_and_password(String Username, String password) {
        // Write code here that turns the phrase above into concrete actions
   //     System.out.println(Username + " password is " + password );
   // }

    //Regex pattern -In Cucumber, Regex (Regular Expression)
   // is used inside step definitions to capture dynamic values from Gherkin steps.
   @When("^User login into application with (.+) and password (.+)$")
    public void user_login_into_application_with_and_password(String Username, String password) {
       System.out.println(Username + " password is " + password );
    }

    @Then("Home page is displayed")
    public void home_page_is_displayed() {
        // Write your code here
        System.out.println("333");
    }

    @Then("Cards are displayed")
    public void cards_are_displayed() {
        // Write code here that turns the phrase above into concrete actions
        System.out.println("444");
    }

    @Given("User is on practice landing page")
    public void user_is_on_practice_landing_page() {
        System.out.println("555");
    }

    @When("User login into application")
    public void user_login_into_application(List<String> data) {
        System.out.println(data.get(0));
        System.out.println(data.get(1));
        System.out.println(data.get(2));
        System.out.println(data.get(3));
    }
}
