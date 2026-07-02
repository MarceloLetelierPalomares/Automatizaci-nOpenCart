package driverConfig;

import constants.Navegador;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Assert;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.net.MalformedURLException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.TimeZone;

public class DriverManager {
	private WebDriver driver;

	/**
	 * Zona horaria del servidor/aplicación; en Azure (Linux) se usa por defecto para que "Hoy" muestre resultados.
	 */
	private static final String ZONA_HORARIA_SERVIDOR = "America/Santiago";

	protected void resolveDriver(Navegador nav, String ambURL) throws MalformedURLException {
		quitDriver();

		String os = System.getProperty("os.name").toLowerCase();
		String tzProp = System.getProperty("timezone");
		if (tzProp != null && !tzProp.trim().isEmpty()) {
			TimeZone.setDefault(TimeZone.getTimeZone(tzProp.trim()));
			System.out.println("\nZona horaria configurada (timezone): " + tzProp.trim());
		} else if (os.contains("linux")) {
			TimeZone.setDefault(TimeZone.getTimeZone(ZONA_HORARIA_SERVIDOR));
			System.out.println("\nZona horaria fijada a " + ZONA_HORARIA_SERVIDOR + " (entorno Linux/Azure) para que el filtro 'Hoy' coincida con el servidor.");
		}
		String horaActual = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
		System.out.println("Hora actual (máquina): " + horaActual + " | Zona: " + TimeZone.getDefault().getID());

		System.out.println("Sistema operativo → "
				+ os + " / versión " + System.getProperty("os.version").toLowerCase() + "\n");
		
		// === DIAGNÓSTICO DE MEMORIA JVM ===
		Runtime runtime = Runtime.getRuntime();
		long maxMemory = runtime.maxMemory();
		long totalMemory = runtime.totalMemory();
		long freeMemory = runtime.freeMemory();
		long usedMemory = totalMemory - freeMemory;

		System.out.println("=== INFORMACIÓN DE MEMORIA JVM ===");
		System.out.println("Memoria Máxima JVM: " + (maxMemory / 1024 / 1024) + " MB");
		System.out.println("Memoria Total JVM: " + (totalMemory / 1024 / 1024) + " MB");
		System.out.println("Memoria Usada JVM: " + (usedMemory / 1024 / 1024) + " MB");
		System.out.println("Memoria Libre JVM: " + (freeMemory / 1024 / 1024) + " MB");
		System.out.println("=====================================\n");

		System.out.println("Navegador solicitado → " + nav);

		// Preferencias de descarga
		HashMap<String, Object> prefs = new HashMap<>();
		String downloadFilepath = "src/test/resources/downloads";

		// Crear directorio de descargas si no existe
		java.io.File downloadDir = new java.io.File(downloadFilepath);
		if (!downloadDir.exists()) {
			downloadDir.mkdirs();
			System.out.println("Directorio de descargas creado: " + downloadDir.getAbsolutePath());
		}

		prefs.put("profile.default_content_settings.popups", 0);
		// Usar ruta absoluta para que Chrome guarde siempre en el mismo directorio (CI/Linux)
		String downloadPathAbs = downloadDir.getAbsolutePath();
		prefs.put("download.default_directory", downloadPathAbs);

		// Windows y Linux (CI): descarga automática sin modal. Mac en local mantiene modal y ~/Downloads
		if (os.contains("windows") || os.contains("linux")) {
			System.out.println("→ Configurando descargas automáticas (sin modal) para " + os);
			prefs.put("download.prompt_for_download", false);
			prefs.put("download.directory_upgrade", true);
			prefs.put("safebrowsing.enabled", true);
			prefs.put("safebrowsing.disable_download_protection", true);
			prefs.put("profile.content_settings.exceptions.automatic_downloads.*.setting", 1);
			prefs.put("profile.default_content_setting_values.automatic_downloads", 1);
		}

		switch (nav) {
			case Chrome:
				System.out.println("Se selecciona Chrome");
				ChromeOptions chromeOptions = new ChromeOptions();

				// Aceptar certificados inseguros (si aplica)
				chromeOptions.setAcceptInsecureCerts(true);
				// PageLoadStrategy para no esperar a cada recurso (imagen, CSS, JS)
				chromeOptions.setPageLoadStrategy(PageLoadStrategy.EAGER);
				// Fijar tamaño con coma antes de headless
				chromeOptions.addArguments("--window-size=1920,1080");

				if (os.contains("linux")) {
					System.out.println("→ corriendo en Linux (headless)");
					chromeOptions.addArguments("--disable-dev-shm-usage");
					chromeOptions.addArguments("--no-sandbox");
					chromeOptions.addArguments("--disable-gpu");
					chromeOptions.addArguments("--headless");
					chromeOptions.addArguments("--ignore-ssl-errors=yes");
					// No repetir --window-size aquí con "x"
				} else if (os.contains("mac")) {
					System.out.println("→ corriendo en macOS (optimizado para CI/CD)");
					//chromeOptions.addArguments("--headless");
					chromeOptions.addArguments("--no-sandbox");
					chromeOptions.addArguments("--disable-dev-shm-usage");
					chromeOptions.addArguments("--disable-gpu");
					chromeOptions.addArguments("--disable-extensions");
					chromeOptions.addArguments("--ignore-ssl-errors=yes");
					chromeOptions.addArguments("--ignore-certificate-errors");
					chromeOptions.addArguments("--disable-web-security");
					chromeOptions.addArguments("--no-first-run");
					chromeOptions.addArguments("--disable-notifications");
					chromeOptions.addArguments("--disable-background-timer-throttling");
					chromeOptions.addArguments("--disable-renderer-backgrounding");
					chromeOptions.addArguments("--disable-backgrounding-occluded-windows");
					chromeOptions.addArguments("--disable-features=TranslateUI");
					chromeOptions.addArguments("--disable-logging");
					chromeOptions.addArguments("--disable-default-apps");
					chromeOptions.addArguments("--disable-sync");
					chromeOptions.addArguments("--disable-translate");
					chromeOptions.addArguments("--disable-background-networking");
				} else if (os.contains("windows")) {
					System.out.println("→ corriendo en Windows Server (optimizado para Azure)");
					//chromeOptions.addArguments("--headless");
					chromeOptions.addArguments("--no-sandbox");
					chromeOptions.addArguments("--disable-dev-shm-usage");
					chromeOptions.addArguments("--disable-gpu");
					chromeOptions.addArguments("--ignore-ssl-errors=yes");
					chromeOptions.addArguments("--disable-extensions");
					chromeOptions.addArguments("--no-first-run");
					chromeOptions.addArguments("--disable-background-timer-throttling");
					chromeOptions.addArguments("--disable-renderer-backgrounding");
					chromeOptions.addArguments("--disable-backgrounding-occluded-windows");
					chromeOptions.addArguments("--disable-features=TranslateUI");
					chromeOptions.addArguments("--disable-logging");
					chromeOptions.addArguments("--disable-default-apps");
					chromeOptions.addArguments("--disable-sync");
					chromeOptions.addArguments("--disable-translate");
					chromeOptions.addArguments("--disable-background-networking");
				}

				WebDriverManager.chromedriver().clearDriverCache().setup();
				chromeOptions.setExperimentalOption("prefs", prefs);
				chromeOptions.addArguments("--disable-features=RemoteAllowOrigins");
				chromeOptions.addArguments("--incognito");

				driver = new ChromeDriver(chromeOptions);
				driver.manage().deleteAllCookies();
				break;

			case Firefox:
				System.out.println("Se selecciona Firefox");
				FirefoxOptions firefoxOptions = new FirefoxOptions();

				// PageLoadStrategy para no esperar a cada recurso
				firefoxOptions.setPageLoadStrategy(PageLoadStrategy.EAGER);

				if (os.contains("linux")) {
					System.out.println("→ corriendo en Linux (headless)");
					firefoxOptions.addArguments("--headless");
					firefoxOptions.addArguments("--width=1920");
					firefoxOptions.addArguments("--height=1080");
				} else if (os.contains("mac")) {
					System.out.println("→ corriendo en macOS (optimizado para CI/CD)");
					firefoxOptions.addArguments("--width=1920");
					firefoxOptions.addArguments("--height=1080");
				} else if (os.contains("windows")) {
					System.out.println("→ corriendo en Windows (optimizado para CI/CD)");
					firefoxOptions.addArguments("--width=1920");
					firefoxOptions.addArguments("--height=1080");
				}

				WebDriverManager.firefoxdriver().setup();
				driver = new FirefoxDriver(firefoxOptions);
				driver.manage().deleteAllCookies();
				break;

			case Edge:
				System.out.println("Se selecciona Edge");
				EdgeOptions edgeOptions = new EdgeOptions();

				// PageLoadStrategy para no esperar a cada recurso
				edgeOptions.setPageLoadStrategy(PageLoadStrategy.EAGER);
				// Fijar tamaño con coma antes de headless
				edgeOptions.addArguments("--window-size=1920,1080");

				if (os.contains("linux")) {
					System.out.println("→ corriendo en Linux (headless)");
					edgeOptions.addArguments("--disable-dev-shm-usage");
					edgeOptions.addArguments("--no-sandbox");
					edgeOptions.addArguments("--disable-gpu");
					edgeOptions.addArguments("--headless");
					edgeOptions.addArguments("--ignore-ssl-errors=yes");
				} else if (os.contains("mac")) {
					System.out.println("→ corriendo en macOS (optimizado para CI/CD)");
					edgeOptions.addArguments("--no-sandbox");
					edgeOptions.addArguments("--disable-dev-shm-usage");
					edgeOptions.addArguments("--disable-gpu");
					edgeOptions.addArguments("--ignore-ssl-errors=yes");
					edgeOptions.addArguments("--ignore-certificate-errors");
				} else if (os.contains("windows")) {
					System.out.println("→ corriendo en Windows (optimizado para CI/CD)");
					edgeOptions.addArguments("--no-sandbox");
					edgeOptions.addArguments("--disable-dev-shm-usage");
					edgeOptions.addArguments("--disable-gpu");
					edgeOptions.addArguments("--ignore-ssl-errors=yes");
					edgeOptions.addArguments("--ignore-certificate-errors");
					edgeOptions.addArguments("--disable-background-timer-throttling");
					edgeOptions.addArguments("--disable-backgrounding-occluded-windows");
					edgeOptions.addArguments("--disable-renderer-backgrounding");
				}

				WebDriverManager.edgedriver().setup();
				driver = new EdgeDriver(edgeOptions);
				driver.manage().deleteAllCookies();
				break;

			default:
				System.out.println("No es posible lanzar el navegador, no se reconoce el navegador: " + nav);
				return;
		}

		// ------------------------------------------------
		// Definir pageLoadTimeout a 120 segundos
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(120));
		// ------------------------------------------------

		// Intentar cargar la URL y, en caso de timeout, reportar fallo controlado
		try {
			driver.get(ambURL);
			System.out.println("Página cargada correctamente → " + driver.getCurrentUrl());
		} catch (TimeoutException tex) {
			System.err.println("Timeout al cargar la página: " + tex.getMessage());
			Assert.fail("La página tardó más de 120 segundos en cargar: " + ambURL);
		}
	}

	protected WebDriver getDriver() {
		return driver;
	}

	protected void quitDriver() {
		if (driver != null) {
			try {
				driver.quit();
			} catch (Exception e) {
				System.out.println("Error al cerrar el navegador: " + e.getMessage());
			} finally {
				driver = null;
			}
		}
	}
}

