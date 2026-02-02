package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class finalPage extends basePage {

    public WebDriver driver;

    public finalPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//input[@placeholder=\"Search photos\"]")
    WebElement txtSearch;

    @FindBy(xpath = "//*[@id=\"wp--skip-link--target\"]/div/div[1]/div[1]/div[1]/form/div/button")
    WebElement btnSearch;

    public void getTxtSearch(String txt) {
        txtSearch.sendKeys(txt);
    }

    public void clickBtnSearch() {
        btnSearch.click();
    }
}
