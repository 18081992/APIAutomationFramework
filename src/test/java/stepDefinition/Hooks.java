package stepDefinition;

import io.cucumber.java.After;
import io.cucumber.java.Before;

import java.io.IOException;

public class Hooks {

    @Before("@DeletePlace")
    public void beforeScenario() throws IOException {
        //execute this code only when place Id is null
        StepDefinition sd = new StepDefinition();
        if(StepDefinition.place_id==null) {
            sd.addPlacePayloadWithAndAnd("Pravin", "India", "Sweden");
            sd.userCallsWithHttpRequest("AddPlaceAPI", "post");
            sd.verifyPlace_IdCreatedMapsToUsing("Pravin", "getPlaceAPI");
        }
    }
    @After
    public void afterHooks() {
    }

}
