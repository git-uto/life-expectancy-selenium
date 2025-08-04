package pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class LandingPage {


    public LandingPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
    @FindBy(how = How.XPATH, using ="//button[normalize-space()='Clear']")
    private WebElement btnClear;
    @FindBy(how =How.XPATH, using ="//input[@aria-label='Search for a country or region']")
    private WebElement txtSearchForCountry;

    public void clickClearButton() {
        btnClear.click();
    }
    public void enterCountryName(String countryName) throws InterruptedException {
        txtSearchForCountry.sendKeys(countryName);
        Thread.sleep(1000);
        txtSearchForCountry.sendKeys(Keys.ENTER); // Press Enter to confirm the selection
    }

}
