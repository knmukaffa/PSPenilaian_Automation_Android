package org.example.PageObject.Android;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.example.Utils.AndroidActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class LoginPage extends AndroidActions {

    AndroidDriver driver;
    WebDriverWait wait;

    boolean indicatorPositiveNegative;

    public LoginPage(AndroidDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(xpath = "//android.widget.ScrollView/android.view.View[2]")
    private WebElement schoolField;
    @AndroidFindBy(xpath = "//android.widget.EditText[@package='com.visiprima.portalsekolahexam']")
    private WebElement searchSchoolField;
    @AndroidFindBy(xpath = "//android.widget.ScrollView/android.widget.EditText[2]")
    private WebElement usernameField;
    @AndroidFindBy(xpath = "//android.widget.ScrollView/android.widget.EditText[3]")
    private WebElement passwordField;
    @AndroidFindBy(xpath = "//android.widget.ScrollView/android.view.View[4]/android.widget.Button")
    private WebElement loginButon;
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"SMP Portal\"]")
    private WebElement schoolName;
    @AndroidFindBy(xpath = "//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View")
    private WebElement snackbarWrongUsernameAndPassword;
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Halo, student rafii\"]")
    private WebElement welcomeText;

    public void inputSchool() throws InterruptedException {
        waitElementVisible(driver, schoolField);
        schoolField.click();
        Thread.sleep(2000);
        searchSchoolField.sendKeys("SMP Portal");
        Thread.sleep(1000);
        schoolName.click();
    }

    public void inputUsername(String username) throws InterruptedException {
        waitElementVisible(driver, usernameField);
        usernameField.sendKeys(username);
        indicatorPositiveNegative = true;
        Thread.sleep(1000);
    }

    public void inputPassword(String password) throws InterruptedException {
        waitElementVisible(driver, passwordField);
        passwordField.sendKeys(password);
        indicatorPositiveNegative = true;
        Thread.sleep(1000);
    }

    public void clickLoginButon() {
        waitElementVisible(driver, loginButon);
        loginButon.click();
    }

    public void loggedinToDashboard(){
        waitElementVisible(driver, welcomeText);
        Assert.assertEquals(welcomeText.getText(),"Halo, student rafii");
    }

    public void wrongUsernameAndPasswordSnackbar(){
        waitElementVisible(driver, snackbarWrongUsernameAndPassword);
        Assert.assertTrue(snackbarWrongUsernameAndPassword.isDisplayed());
    }

}
