package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PracticePage {
    WebDriver driver;
    WebElement testLoginpageButton;

    public PracticePage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getTestLoginpageButton() {
        return driver.findElement(By.linkText("Test Login Page"));
    }

    //-------------------------------------------------

    public void clickOnTestloginPageButton(){
        getTestLoginpageButton().click();
    }
}
