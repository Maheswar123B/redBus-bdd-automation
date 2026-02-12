package stepdefinitions;

import base.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import pages.RedBusHomePage;

public class RedBusSteps {

    RedBusHomePage home;

    @Before
    public void setup() {
        DriverFactory.initDriver();
        home = new RedBusHomePage(DriverFactory.getDriver());
    }

    @Given("user opens the browser")
    public void user_opens_browser() {
        // Browser opened via @Before
    }

    @When("user opens redBus application")
    public void user_opens_redbus() {
        home.openRedBus();
    }

    @And("user enters source {string}")
    public void user_enters_source(String source) {
        home.enterSource(source);
    }

    @And("user enters destination {string}")
    public void user_enters_destination(String destination) {
        home.enterDestination(destination);
    }

    @And("user selects journey date")
    public void user_selects_date() {
        home.selectDate();
    }

    @And("user clicks on search")
    public void user_clicks_search() {
        home.clickSearch();
    }

    @And("user selects a bus")
    public void user_selects_bus() {
        home.chooseBus();
    }

    @Then("user selects a seat")
    public void user_selects_seat() {
        home.selectSeat();
    }

    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
