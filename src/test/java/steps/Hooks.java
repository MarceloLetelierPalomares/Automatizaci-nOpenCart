package steps;


import driverConfig.DriverContext;
import io.cucumber.java.*;
import io.qameta.allure.Allure;
import io.qameta.allure.model.Status;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;



public class Hooks{
    public WebDriver driver;
    private Scenario scenario;
    private static String takeEvidence;

    static {
        takeEvidence = System.getProperty("evidence", "fullEvidence");
    }

    @Before
    public void setUp(Scenario scenario)throws Throwable {
        this.scenario = scenario;
    }

    @BeforeStep
    public void beforeEachStep(Scenario scenario) {
        System.out.println("Ejecutando paso: " + scenario.getName());
        ocultarHookDelReporte();
    }

    @AfterStep
    public void capturarEvidencia(Scenario scenario) {
        try {
            if (DriverContext.getDriver() != null) {
                if (scenario.isFailed()) {
                    generateEvidence(scenario, "[FAIL] Screenshot");
                } else if (Hooks.takeEvidence.equalsIgnoreCase("fullEvidence")) {
                    generateEvidence(scenario, "Screenshot");
                }
            }
        } catch (Exception e) {
            System.out.println("No se pudo capturar la evidencia: " + e.getMessage());
        } finally {
            ocultarHookDelReporte();
        }
    }

    private void ocultarHookDelReporte() {
        try {
            String stepUuid = Allure.getLifecycle().getCurrentTestCaseOrStep().orElse(null);
            if (stepUuid != null && !stepUuid.isEmpty()) {
                Allure.getLifecycle().updateStep(stepUuid, step -> {
                    step.setStatus(Status.SKIPPED);
                    String nombreStep = step.getName();
                    if (nombreStep != null &&
                            (nombreStep.contains("beforeEachStep") ||
                                    nombreStep.contains("capturarEvidencia"))) {
                        step.setName("");
                    }
                });
            }
        } catch (Exception e) {
            // No crítico si falla ocultar hooks
        }
    }

    @After
    public void tearDown(Scenario scenario) {
        if (DriverContext.getDriver() != null) {
            DriverContext.quitDriver();
        }
    }


    private void generateEvidence(Scenario scenario, String imageRefName) {
        try {
            byte[] screenshot = ((TakesScreenshot) DriverContext.getDriver())
                    .getScreenshotAs(OutputType.BYTES);

            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

            String fileName = imageRefName + "_" + timestamp;

            scenario.attach(screenshot, "image/png", fileName);

        } catch (Exception e) {
            System.out.println("No se pudo generar la evidencia: " + e.getMessage());
        }
    }

    @AfterAll
    public static void afterAll() {
        DriverContext.quitDriver();
        System.out.println("Finalizaron todas las pruebas.");
    }
}
