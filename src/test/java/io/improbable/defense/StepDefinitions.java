package io.improbable.defense;

import io.cucumber.java.en.*;

import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.BDDAssertions.then;

public class StepDefinitions {

    final Path testPath = Path.of("src/test/resources/TestLayout.csv");
    CommunicationLayout communicationLayout;
    Throwable thrown;
    int largestNetwork;

    @Given("an example scenario")
    public void anExampleScenario() {
    }

    @When("all step definitions are implemented")
    public void allStepDefinitionsAreImplemented() {
    }

    @Then("the scenario passes")
    public void theScenarioPasses() {
    }

    @Given("a CSV file describes the units' connection as listed")
    public void setup_csv_file(String csvData) throws IOException {
        Files.writeString(testPath, csvData);
    }

    @When("the units and their connections are evaluated")
    public void the_units_and_their_connections_are_evaluated() {
        thrown = catchThrowable(() -> {
            communicationLayout = new CommunicationLayout(new FileReader(testPath.toAbsolutePath().toString()));
            communicationLayout.buildConnections();
            largestNetwork = communicationLayout.getLargestCommunicationNetwork();
        });
    }

    @Then("the highest number of connections should be {int}")
    public void the_highest_number_of_connections_should_be(Integer expectedConnection) {
        then(largestNetwork)
                .isEqualTo(expectedConnection);
    }

    @Then("a runtime exception should be thrown")
    public void a_runtime_exception_should_be_thrown() {
        System.out.println(thrown.getMessage());
        then(thrown)
                .isInstanceOf(RuntimeException.class);
    }
}
