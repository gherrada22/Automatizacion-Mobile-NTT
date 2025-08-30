package com.gherrada22.saucelabs;

import io.appium.java_client.android.AndroidDriver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class BaseTest {

    public AndroidDriver driver;

    @BeforeEach
    public void setUp() throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Android");
        
        // Para obtener este nombre, con el emulador corriendo,
        // abre una terminal y ejecuta: adb devices
        caps.setCapability("deviceName", "emulator-5554"); 
                                                           
        caps.setCapability("automationName", "UiAutomator2");
        
        // --- ¡¡ACCIÓN REQUERIDA!! ---
        // Cambia esta ruta a la ubicación REAL del archivo .apk en tu sistema.
        caps.setCapability("app", "/home/gherrada22/Descargas/mda-2.0.2-23.apk"); 
        // -------------------------
        
        caps.setCapability("appPackage", "com.saucelabs.mydemoapp.rn");
        caps.setCapability("appActivity", ".MainActivity");

        // Conecta con el servidor Appium que debe estar corriendo en localhost:4723
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), caps);
        
        // Una espera implícita. Si no encuentra un elemento, reintentará durante 10 segundos.
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
