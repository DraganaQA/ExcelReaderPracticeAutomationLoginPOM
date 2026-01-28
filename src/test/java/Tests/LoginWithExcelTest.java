package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginWithExcelTest extends BaseTest {
    @BeforeMethod
    public void pageSetUp(){
        driver.navigate().to("https://practicetestautomation.com/");
        homePage.clickOnPracticeButton();
        practicePage.clickOnTestloginPageButton();
    }


    @Test
    public void userCanLoginWithValidCredentials(){
        String validUsername = excelReader.getStringData("LoginTest", 1, 0);
        String validPassword = excelReader.getStringData("LoginTest", 1,1);
        loginPage.inputUsername(validUsername);
        loginPage.inputPassword(validPassword);
        loginPage.clicOnSubmitButton();
        Assert.assertTrue(profilePage.getLogOutButton().isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(),"https://practicetestautomation.com/logged-in-successfully/");
    }

    @Test
    public void userCanNotLoginWithInvalidUsername(){
        String invalidUsername = excelReader.getStringData("LoginTest", 1, 2);
        String validPassword = excelReader.getStringData("LoginTest", 1,1);
        loginPage.inputUsername(invalidUsername);
        loginPage.inputPassword(validPassword);
        loginPage.clicOnSubmitButton();
        Assert.assertTrue(loginPage.getSubmitButton().isDisplayed());
        Assert.assertTrue(loginPage.getErrorMessage().isDisplayed());
        Assert.assertTrue(loginPage.getErrorMessage().getText().contains("username is invalid"));
    }

    @Test
    public void userCanNotLoginWithInvalidPassword(){
        String validUsername = excelReader.getStringData("LoginTest", 1, 0);
        String invalidPassword = excelReader.getStringData("LoginTest", 1,3);
        loginPage.inputUsername(validUsername);
        loginPage.inputPassword(invalidPassword);
        loginPage.clicOnSubmitButton();
        Assert.assertTrue(loginPage.getSubmitButton().isDisplayed());
        Assert.assertTrue(loginPage.getErrorMessage().isDisplayed());
        Assert.assertTrue(loginPage.getErrorMessage().getText().contains("password is invalid"));
    }

    @Test
    public void userCanNotLoginWithInvalidUsernameAndInvalidPassword(){
        String invalidUsername = excelReader.getStringData("LoginTest", 1, 2);
        String invalidPassword = excelReader.getStringData("LoginTest", 1,3);
        loginPage.inputUsername(invalidUsername);
        loginPage.inputPassword(invalidPassword);
        loginPage.clicOnSubmitButton();
        Assert.assertTrue(loginPage.getSubmitButton().isDisplayed());
        Assert.assertTrue(loginPage.getErrorMessage().isDisplayed());
    }

}
