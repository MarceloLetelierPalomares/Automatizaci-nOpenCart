package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;
import steps.Hooks;




@RunWith(Cucumber.class)
@CucumberOptions(glue = {"steps.Hooks", "steps.OpenCart"},
                 features = "src/test/resources/features/OpenCart",
                 tags = "@OpenCart and not @Ignore",
		plugin = {"pretty",
				"json:results/cucumber.json",
				"junit:results/cucumber.xml"},
                 monochrome = true)

public class WebBaseRunner extends Hooks {
}
