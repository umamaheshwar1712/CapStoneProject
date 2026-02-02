package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class homePage extends basePage {

    public WebDriver driver;

    public homePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(
            xpath = "//*[@class=\"global-header__desktop-get-wordpress-container is-layout-flow wp-block-group-is-layout-flow\"]//a[@href=\"https://wordpress.org/download/\"]"
    )
    public WebElement btn;

    /*
    public String getTitle() {
        return driver.getTitle();
    }
    */

    public void ckickBtn() {
        btn.click();
    }
}
