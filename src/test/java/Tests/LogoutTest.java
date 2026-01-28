package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LogoutTest extends BaseTest {
    @BeforeMethod
    public void pageSetUp(){
        driver.navigate().to("https://practicetestautomation.com/");
        homePage.clickOnPracticeButton();
        practicePage.clickOnTestloginPageButton();
    }

    @Test
    public void userCanLogOut(){
        String validUsername = "student";
        String validPassword = "Password123";
        String expectedURL = "https://practicetestautomation.com/practice-test-login/";
        loginPage.inputUsername(validUsername);
        loginPage.inputPassword(validPassword);
        loginPage.clicOnSubmitButton();
        Assert.assertTrue(profilePage.getLogOutButton().isDisplayed());
        profilePage.clickOnLogOutButton();
        Assert.assertTrue(loginPage.getSubmitButton().isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(),expectedURL);
    }

    @AfterMethod
    public void clearData() {
        driver.manage().deleteAllCookies();
    }


}
