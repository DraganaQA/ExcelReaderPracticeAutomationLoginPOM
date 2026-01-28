package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp(){
        driver.navigate().to("https://practicetestautomation.com/");
        homePage.clickOnPracticeButton();
        practicePage.clickOnTestloginPageButton();
    }
    @Test
    public void userCanLogIn(){
        String validUsername = "student";
        String validPassword = "Password123";
        loginPage.inputUsername(validUsername);
        loginPage.inputPassword(validPassword);
        loginPage.clicOnSubmitButton();
        Assert.assertTrue(profilePage.getLogOutButton().isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(),"https://practicetestautomation.com/logged-in-successfully/");
    }

    @Test(priority = 1)
    public void userCanNotLoginWithInvalidUsername(){
        String invalidUserName = "non student";
        String validPassword= "Password123";
        loginPage.inputUsername(invalidUserName);
        loginPage.inputPassword(validPassword);
        loginPage.clicOnSubmitButton();
        Assert.assertTrue(loginPage.getSubmitButton().isDisplayed());
        Assert.assertTrue(loginPage.getErrorMessage().isDisplayed());
        Assert.assertTrue(loginPage.getErrorMessage().getText().contains("username is invalid"));

    }

    @AfterMethod
    public void clearData() {
        driver.manage().deleteAllCookies();
    }
}
