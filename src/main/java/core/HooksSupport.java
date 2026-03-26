package core;

import io.cucumber.java.Scenario;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public final class HooksSupport {

    private static final String SCREENSHOT_FOLDER = "target/screenshots";
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    private HooksSupport() {
    }

    public static void attachScreenshotOnFailure(Scenario scenario) {
        if (!scenario.isFailed()) {
            return;
        }

        WebDriver driver = DriverFactory.getDriver();
        if (driver == null) {
            return;
        }

        if (!(driver instanceof TakesScreenshot)) {
            return;
        }

        byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        scenario.attach(screenshot, "image/png", buildScenarioFileName(scenario));
    }

    public static String saveScreenshot(Scenario scenario) {
        WebDriver driver = DriverFactory.getDriver();
        if (driver == null) {
            return null;
        }

        if (!(driver instanceof TakesScreenshot)) {
            return null;
        }

        try {
            createScreenshotFolder();

            File sourceFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String fileName = buildScenarioFileName(scenario) + ".png";
            Path targetPath = Paths.get(SCREENSHOT_FOLDER, fileName);

            Files.copy(sourceFile.toPath(), targetPath);

            return targetPath.toString();
        } catch (IOException exception) {
            throw new IllegalStateException("Erro ao salvar screenshot.", exception);
        }
    }

    public static String buildScenarioFileName(Scenario scenario) {
        String scenarioName = sanitize(scenario.getName());
        String timestamp = LocalDateTime.now().format(FORMATTER);
        return scenarioName + "_" + timestamp;
    }

    public static void logScenarioStart(Scenario scenario) {
        System.out.println("==================================================");
        System.out.println("INICIANDO CENÁRIO: " + scenario.getName());
        System.out.println("TAGS: " + scenario.getSourceTagNames());
        System.out.println("==================================================");
    }

    public static void logScenarioEnd(Scenario scenario) {
        System.out.println("==================================================");
        System.out.println("FINALIZANDO CENÁRIO: " + scenario.getName());
        System.out.println("STATUS: " + scenario.getStatus());
        System.out.println("==================================================");
    }

    private static void createScreenshotFolder() throws IOException {
        Path folderPath = Paths.get(SCREENSHOT_FOLDER);
        if (!Files.exists(folderPath)) {
            Files.createDirectories(folderPath);
        }
    }

    private static String sanitize(String value) {
        return value == null
                ? "cenario"
                : value.replaceAll("[^a-zA-Z0-9-_]", "_");
    }
}
