package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.LandingPage;
import utils.DriverFactory;

import java.util.Arrays;
import java.util.List;

public class LifeExpectancyChartComparisonTest {
    private LandingPage landingPage;
    private String baseUrl = "https://ourworldindata.org/grapher/life-expectancy";
    private final List<String> countries = Arrays.asList("Kenya", "Uganda","Burkina Faso");

    @BeforeClass
    public void setup()
    {
        WebDriver driver = DriverFactory.getDriver();
        landingPage = new LandingPage(driver);
        driver.get(baseUrl);
    }
    @Test
    public void testCountryComparison2020() throws InterruptedException {
        landingPage.clickClearButton();
        for (String country : countries) {
            landingPage.enterCountryName(country);
        }
    }
}
