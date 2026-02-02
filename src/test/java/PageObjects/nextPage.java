package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class nextPage extends basePage {

    public WebDriver driver;

    public nextPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//h1[text()=\"Get WordPress\"]")
    WebElement text;

    @FindBy(xpath = "//span[text()=\"Community\"]/parent::*")
    WebElement btnCommunity;

    @FindBy(xpath = "//span[text()=\"Photo Directory\"]")
    WebElement btnPhotoDirectory;

    public String getText() {
        return text.getText();
    }

    public void clickBtnCommunity() {
        btnCommunity.click();
    }

    public void clickBtnPhotoDirectory() {
        btnPhotoDirectory.click();
    }
}
