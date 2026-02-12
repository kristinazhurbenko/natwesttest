package org.rest_api;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.config.HeaderConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.response.Response;
import org.rest_api.model.requests.AddObjectRequest;

import java.util.List;

import static net.serenitybdd.rest.SerenityRest.given;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.rest_api.configuration.RequestConfiguration.BASE_URL;

public class ItemStepDefinitions {
    private final AddObjectRequest addObjectRequest = new AddObjectRequest();

    private Response response;

    @Given("a {string} item")
    public void aItemIsCreated(String name) {
        addObjectRequest.setName(name);
    }

    @And("is a {string} CPU model")
    public void isACPUModel(String cpuModel) {
        addObjectRequest.getData().setCpuModel(cpuModel);
    }

    @And("has a price of {string}")
    public void hasAPriceOf(String price) {
        addObjectRequest.getData().setPrice(Double.parseDouble(price));
    }

    @When("the request to add the item is made")
    @And("the item is created")
    public void theRequestToAddTheItemIsMade() {
        response = given().config(RestAssuredConfig.config().headerConfig(HeaderConfig.headerConfig()))
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(addObjectRequest)
                .post("/objects")
                .then()
                .extract().response();
    }

    @Then("a {int} response code is returned")
    public void aResponseCodeIsReturned(int statusCode) {
        assertThat(response.getStatusCode()).isEqualTo(statusCode);
    }

    @And("a {string} is created")
    @And("the response contains {string}")
    @When("the request to get {string} is made")
    public void itemIsCreated(String name) {
        given().baseUri(BASE_URL)
                .get("/objects/" + response.jsonPath().getString("id"))
                .then()
                .body("name", equalTo(name));
    }

    @When("the request to list items with ids {string}, {string} and {string} is made")
    public void itemsWithIdsAndAreCreated(String id1, String id2, String id3) {
        response = given().baseUri(BASE_URL)
                .get("/objects?id={id1}&id={id2}&id={id3}", id1, id2, id3)
                .then()
                .statusCode(200)
                .extract().response();
    }

    @And("the response contains:")
    public void theResponseContains(DataTable dataTable) {
        List<String> items = dataTable.asList();
        for (int i = 1, j = 0; i < items.size(); i++, j++) {
            assertThat(response.jsonPath().getString("[" + j + "].name")
                    .contains(items.get(i)))
                    .withFailMessage("Expected item name to contain: " + items.get(i) + " but was: " + response.jsonPath().getString("[" + j + "].name"))
                    .isTrue();
        }
    }


    @When("following bad request is sent:")
    public void followingBadRequestIsSent(String requestBody) {
        response = given().baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(requestBody)
                .post("/objects")
                .then()
                .extract().response();
    }

    @When("the request to get item with id {string} is made")
    public void theRequestToGetItemWithIdIsMade(String id) {
        response = given().baseUri(BASE_URL)
                .get("/objects/" + id)
                .then()
                .extract().response();
    }
}
