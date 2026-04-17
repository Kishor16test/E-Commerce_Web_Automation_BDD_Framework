package Hooks;

import LibraryFiles.DriverFactories;
import LibraryFiles.UtilityClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import java.io.IOException;

public class CoreHooks extends DriverFactories {

    @Before
    public void openBrowser()
    {
        DriverFactories.initializeBrowser("chrome");
    }

    @After
    public void closeBrowser(Scenario sce) throws IOException {
        if(sce.isFailed())
        {
            UtilityClass.captureScreenshot(sce);
        }
        DriverFactories.driver.quit();
    }

}

