package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import PageObjects.finalPage;
import PageObjects.homePage;
import PageObjects.imagePage;
import PageObjects.nextPage;

public class MyStepdefs {

    public WebDriver driver;
    public homePage hp;
    public nextPage np;
    public finalPage fp;
    public imagePage ip;

    @Given("User launches Chrome browser")
    public void userLaunchesChromeBrowser() {
        driver = new ChromeDriver();
        System.out.println(">>> Chrome launch step executed");
        hp = new homePage(driver);
    }

    @When("User opens URL {string}")
    public void userOpensURL(String url) {
        driver.get(url);
        driver.manage().window().maximize();
    }

    @Then("Page title should be {string}")
    public void pageTitleShouldBe(String actTitle) {
        String expTitle = driver.getTitle();
        Assert.assertEquals(expTitle, actTitle);
    }

    @When("User hovers on Download & Extend and clicks Get WordPress")
    public void userHoversOnDownloadExtendAndClicksGetWordPress() {
        Actions ac = new Actions(driver);
        ac.moveToElement(hp.btn).click().build().perform();
    }

    @Then("Page should contain text {string}")
    public void pageShouldContainText(String text) {
        np = new nextPage(driver);
        String txt = np.getText();
        Assert.assertEquals(txt, text);
    }

    @When("User clicks on Community and clicks Photo Directory")
    public void userClicksOnCommunityAndClicksPhotoDirectory() {
        np.clickBtnCommunity();
        np.clickBtnPhotoDirectory();
    }

    @And("User searches for picture {string}")
    public void userSearchesForPicture(String searchItem) {
        fp = new finalPage(driver);
        fp.getTxtSearch(searchItem);
        fp.clickBtnSearch();
    }

    @Then("Pictures should be displayed")
    public void picturesShouldBeDisplayed() {
        ip = new imagePage(driver);
        boolean flowerFound = false;

        for (WebElement image : ip.images) {

            String altText = image.getAttribute("alt");

            // System.out.println("ALT: " + altText);

            if (altText != null && altText.toLowerCase().contains("flower")) {
                flowerFound = true;
                break;
            }
        }
    }
}
