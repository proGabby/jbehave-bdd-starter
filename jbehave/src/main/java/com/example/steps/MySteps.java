package com.example.steps;

import org.jbehave.core.annotations.Given;
import org.jbehave.core.annotations.Pending;
import org.jbehave.core.annotations.Then;
import org.jbehave.core.annotations.When;
import org.junit.Assert;
import com.example.model.Thing;

public class MySteps {

    private final ThreadLocal<Thing> thingStash = new ThreadLocal<>();

    private Thing getThing() {
        return this.thingStash.get();
    }

    @Given("I have a Thing with an item named $name")
    public void givenIHaveAThingWithAnItemNamed(String name) {
        Thing thing = new Thing(name);
        thingStash.set(thing);
    }

    @When("I add an item named $name")
    public void whenIAddAnItemNamed(String name) {
        getThing().addThing(name);
    }

    @Then("My thing has $count items")
    public void thenThingHasCount(int count) {
        org.junit.Assert.assertEquals(count, getThing().getThingCount());
    }

    @Then("My thing has an item named $name")
    public void thenThingHasName(String name) {
        org.junit.Assert.assertTrue(getThing().hasThing(name));
    }
}
