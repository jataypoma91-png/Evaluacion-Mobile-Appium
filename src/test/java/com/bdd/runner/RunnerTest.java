package com.bdd.runner;

import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.Cucumber;
import org.junit.runner.RunWith;
import org.junit.BeforeClass;
import org.junit.AfterClass;
import com.mobile.Util;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.bdd.glue","com.bdd.step"},
        plugin = {"pretty", "json:target/cucumber.json", "io.qameta.allure.cucumber6jvm.AllureCucumber6Jvm"},
        tags = "@AgregarCarrito",

        monochrome = true
)
public class RunnerTest {

    @BeforeClass
    public static void beforeExecution() {
        Util.logger(RunnerTest.class).info("BEFORE >>>");
    }

    @AfterClass
    public static void afterExecution() {
        Util.logger(RunnerTest.class).info("AFTER >>>");
    }
}

