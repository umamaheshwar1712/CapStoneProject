package PageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class imagePage extends basePage {

    WebDriver driver;

    public imagePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//ul[contains(@class,'wp-block-post-template')]//img")
    public List<WebElement> images;
}
