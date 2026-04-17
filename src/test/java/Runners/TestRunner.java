package Runners;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;



@CucumberOptions(
        features ="C:\\Users\\Admin\\IdeaProjects\\E-commerce_Web_Auromation\\src\\test\\java\\Features\\E-Commerce.feature",
        glue = {"Hooks","Steps"},
        tags = "@e2e",
        publish = true,
        plugin = {"pretty","html:target/CucumberReports/E-Commerce_report.html"}

)

public class TestRunner extends AbstractTestNGCucumberTests {



}


