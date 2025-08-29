import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.github.cdimascio.dotenv.Dotenv;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import java.io.File;

public class AndroidBaseConfig {

    protected static AndroidDriver driver;
    protected static AppiumDriverLocalService service;

    public static final Dotenv dotenv = Dotenv.configure()
            .directory("src/test/resources")  // Sesuaikan dengan lokasi file
            .filename("DataTesting.env") // atau "account.env" jika tetap menggunakan nama itu
            .load();

    @BeforeMethod
    public void androidConfig(){

        String HOME = System.getProperty("user.home");
        String appiumJS = "/AppData/Roaming/npm/node_modules/appium/build/lib/main.js";

        service = new AppiumServiceBuilder().withAppiumJS(new File(HOME+appiumJS))
                .withIPAddress("127.0.0.1").usingPort(4723).build();

        service.start();

        String DIR = System.getProperty("user.dir");
        String APK = "/src/test/resources/PS-061225.apk";

        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("platformName", "Android");
        capabilities.setCapability("app", DIR + APK);
        capabilities.setCapability("appPackage", "com.visiprima.portalsekolahexam");
        capabilities.setCapability("appActivity", "com.visiprima.portalsekolahexam.MainActivity");
        capabilities.setCapability("automationName", "UiAutomator2");
        capabilities.setCapability("udid", "R9CW5042T9N");

        driver = new AndroidDriver(capabilities);

    }

    @AfterMethod
    public void tearDown(){

        driver.quit();
        service.stop();

    }

}
