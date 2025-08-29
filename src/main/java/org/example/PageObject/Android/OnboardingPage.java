package org.example.PageObject.Android;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.example.Utils.AndroidActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class OnboardingPage extends AndroidActions {

    AndroidDriver driver;

    public OnboardingPage(AndroidDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"com.visiprima.portalsekolahexam:id/btnSkip\"]")
    private WebElement onboardSkipBtn;

    public void clickOnboardSkipBtn(){
        onboardSkipBtn.click();
    }


}
