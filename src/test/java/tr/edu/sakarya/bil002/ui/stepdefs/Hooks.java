package tr.edu.sakarya.bil002.ui.stepdefs;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import tr.edu.sakarya.bil002.ui.support.DriverManager;

public class Hooks {

    @Before
    public void tarayiciyiBaslat() {
        DriverManager.start();
    }

    @After
    public void tarayiciyiKapat(Scenario scenario) throws IOException {
        if (scenario.isFailed() && DriverManager.get() != null) {
            byte[] image = ((TakesScreenshot) DriverManager.get()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(image, "image/png", "Başarısız senaryo");
            Path directory = Path.of("target", "screenshots");
            Files.createDirectories(directory);
            String safeName = scenario.getName().replaceAll("[^a-zA-Z0-9-_]", "_");
            Files.write(directory.resolve(safeName + ".png"), image);
        }
        DriverManager.stop();
    }
}
