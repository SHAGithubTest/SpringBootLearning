package stepDefinition;

import httpUtils.RestAssuredUtils;
import httpUtils.HttpUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.restassured.response.Response;
import utilities.FixtureLoader;

import java.io.IOException;

import static org.hamcrest.Matchers.*;

public class StudentApiSteps {
    private String studentPayload;
    private Response response;
    private Long studentId;
    private Scenario scenario;

    @Before
    public void captureScenario(Scenario scenario) {
        this.scenario = scenario;
    }

    @Given("a valid student payload")
    public void aValidStudentPayload() throws IOException {
        studentPayload = FixtureLoader.read("fixtures/student.json");
    }

    @When("I create a student")
    public void iCreateAStudent() {
        // response = HttpUtils.post("/students", studentPayload);
        response = RestAssuredUtils.post("/students", studentPayload);
        recordResponse("POST /students");
    }

    @Then("the response status is {int}")
    public void theResponseStatusIs(int statusCode) {
        response.then().statusCode(statusCode);
    }

    @And("the response contains the created student")
    public void theResponseContainsTheCreatedStudent() {
        response.then()
                .body("name", equalTo("BDD Student"))
                .body("email", equalTo("bdd.student@example.com"));
        studentId = response.jsonPath().getLong("id");
    }

    @When("I retrieve the created student")
    public void iRetrieveTheCreatedStudent() {
        // response = HttpUtils.get("/students/" + studentId);
        response = RestAssuredUtils.get("/students/" + studentId);
        recordResponse("GET /students/" + studentId);
    }

    @When("I list students")
    public void iListStudents() {
        // response = HttpUtils.get("/students");
        response = RestAssuredUtils.get("/students");
        recordResponse("GET /students");
    }

    @And("the response includes the created student")
    public void theResponseIncludesTheCreatedStudent() {
        assertResponseContainsStudentId(true);
    }

    @And("the response does not include the created student")
    public void theResponseDoesNotIncludeTheCreatedStudent() {
        assertResponseContainsStudentId(false);
    }

    @When("I delete the created student")
    public void iDeleteTheCreatedStudent() {
        // response = HttpUtils.delete("/students/" + studentId);
        response = RestAssuredUtils.delete("/students/" + studentId);
        recordResponse("DELETE /students/" + studentId);
    }

    private void recordResponse(String request) {
        String responseDetails = request + " -> " + response.statusCode() + "\n" + response.getBody().asString();

        System.out.println(responseDetails);

        if (scenario != null) {
            scenario.log(responseDetails);
            scenario.attach(response.getBody().asString(), "application/json", request);
        }
    }

    private void assertResponseContainsStudentId(boolean expected) {
        if (expected) {
            response.then().body("id", hasItem(studentId.intValue()));
        } else {
            response.then().body("id", not(hasItem(studentId.intValue())));
        }
    }
}
