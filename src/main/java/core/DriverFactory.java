package core;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public final class DriverFactory {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    private static final ThreadLocal<Path> USER_DATA_DIR = new ThreadLocal<>();

    private DriverFactory() {
    }

    public static void startDriver() {
        String systemBrowser = System.getProperty("browser");
        String configBrowser = ConfigReader.get("browser");

        String browser = systemBrowser != null && !systemBrowser.trim().isEmpty()
                ? systemBrowser
                : configBrowser;

        String systemHeadless = System.getProperty("headless");
        String configHeadless = ConfigReader.get("headless");

        System.out.println("System property headless = " + systemHeadless);
        System.out.println("ConfigReader headless    = " + configHeadless);

        boolean headless = Boolean.parseBoolean(
                systemHeadless != null && !systemHeadless.trim().isEmpty()
                        ? systemHeadless
                        : configHeadless
        );

        if (!"chrome".equalsIgnoreCase(browser)) {
            throw new IllegalArgumentException("Navegador não suportado: " + browser);
        }

        try {
            ChromeOptions options = new ChromeOptions();

            String osName = System.getProperty("os.name").toLowerCase();
            String chromeBinary = resolveChromeBinary(osName);

            if (chromeBinary != null && !chromeBinary.isBlank()) {
                options.setBinary(chromeBinary);
            }

            Path userDataDir = Files.createTempDirectory("chrome-profile-");
            USER_DATA_DIR.set(userDataDir);

            options.addArguments("--user-data-dir=" + userDataDir.toAbsolutePath());
            options.addArguments("--window-size=1920,1080");
            options.addArguments("--disable-extensions");

            if (osName.contains("linux")) {
                options.addArguments("--no-sandbox");
                options.addArguments("--disable-dev-shm-usage");
            }

            if (headless) {
                options.addArguments("--headless=new");
            }

            System.out.println("Browser: chrome");
            System.out.println("Headless: " + headless);
            System.out.println("OS: " + osName);
            System.out.println("Binary: " + (chromeBinary != null ? chromeBinary : "auto-detect"));
            System.out.println("Profile dir: " + userDataDir.toAbsolutePath());

            WebDriver driver = new ChromeDriver(options);

            driver.manage().timeouts().implicitlyWait(
                    Duration.ofSeconds(Long.parseLong(ConfigReader.get("implicitWaitSeconds")))
            );

            DRIVER.set(driver);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao iniciar o ChromeDriver", e);
        }
    }

    private static String resolveChromeBinary(String osName) {
        try {
            if (osName.contains("win")) {
                Path chrome64 = Path.of("C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe");
                if (Files.exists(chrome64)) {
                    return chrome64.toString();
                }

                Path chrome86 = Path.of("C:\\Program Files (x86)\\Google\\Chrome\\Application\\chrome.exe");
                if (Files.exists(chrome86)) {
                    return chrome86.toString();
                }

                Path edge = Path.of("C:\\Program Files (x86)\\Microsoft\\Edge\\Application\\msedge.exe");
                if (Files.exists(edge)) {
                    return edge.toString();
                }

                return null;
            }

            if (osName.contains("linux")) {
                Path chromium = Path.of("/usr/bin/chromium-browser");
                if (Files.exists(chromium)) {
                    return chromium.toString();
                }

                Path chrome = Path.of("/usr/bin/google-chrome");
                if (Files.exists(chrome)) {
                    return chrome.toString();
                }

                return null;
            }

            return null;
        } catch (Exception e) {
            return null;
        }
    }

    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            driver.quit();
            DRIVER.remove();
        }

        Path userDataDir = USER_DATA_DIR.get();
        if (userDataDir != null) {
            try {
                Files.walk(userDataDir)
                        .sorted((a, b) -> b.compareTo(a))
                        .forEach(path -> {
                            try {
                                Files.deleteIfExists(path);
                            } catch (Exception ignored) {
                            }
                        });
            } catch (Exception ignored) {
            }
            USER_DATA_DIR.remove();
        }
    }
}