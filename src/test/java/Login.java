import org.example.PageObject.Android.LoginPage;
import org.example.PageObject.Android.OnboardingPage;
import org.testng.annotations.Test;

public class Login extends AndroidBaseConfig{


    @Test(priority = 1)
    public void loginWithValidData() throws InterruptedException {
        OnboardingPage onboardingPage = new OnboardingPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        onboardingPage.clickOnboardSkipBtn();
        loginPage.inputSchool();
        loginPage.inputUsername(dotenv.get("VALID_USERNAME"));
        loginPage.inputPassword(dotenv.get("VALID_PASSWORD"));
        loginPage.clickLoginButon();
        loginPage.loggedinToDashboard();

        Thread.sleep(1500);
    }

    @Test(priority = 2)
    public void loginWithWrongUsernameOrPassword() throws InterruptedException {
        OnboardingPage onboardingPage = new OnboardingPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        onboardingPage.clickOnboardSkipBtn();
        loginPage.inputSchool();
        loginPage.inputUsername(dotenv.get("WRONG_USERNAME"));
        loginPage.inputPassword(dotenv.get("WRONG_PASSWORD"));
        loginPage.clickLoginButon();
        loginPage.wrongUsernameAndPasswordSnackbar();

        Thread.sleep(1500);
    }

}
