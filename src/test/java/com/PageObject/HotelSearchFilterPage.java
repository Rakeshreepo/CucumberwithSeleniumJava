package com.PageObject;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HotelSearchFilterPage {
	
	protected WebDriver driver;
	
	private By txt_getUserName = By.id("header_lblHeading");
	
	private By dd_selectCountry = By.id("Search1_DrpCountry");
	
	private By dd_selectCity = By.id("Search1_DrpCity");
	
	private By btn_search = By.id("Search1_BtnSearch");
	
	public HotelSearchFilterPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	/**
	 * Waits until the element located by the given locator is visible on the page.
	 *
	 * @param locator          The By locator to find the element.
	 * @param timeoutInSeconds Maximum time to wait for visibility.
	 * @return The visible WebElement.
	 * @throws TimeoutException if the element is not visible within the timeout.
	 */
	public WebElement waitForElementVisible(By locator, int timeoutInSeconds) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
	    return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	/**
	 * Retrieves the username displayed on the page by waiting for the username element to be visible.
	 *
	 * @return The username text if found; otherwise, returns null.
	 */
	public String getUserName() {
	    try {
	        WebElement title = this.waitForElementVisible(txt_getUserName, 10);
	        return title.getText();
	    } catch (Exception e) {
	        e.printStackTrace();
	        return null;
	    }
	}
    
	/**
	 * Selects a country from the country dropdown by its visible text.
	 *
	 * @param countryName The visible text of the country to select.
	 */
    public void selectCountryByVisibleText(String countryName) {
        Select countryDropdown = new Select(driver.findElement(dd_selectCountry));
        countryDropdown.selectByVisibleText(countryName);
    }
    
    /**
     * Selects a city from the city dropdown by its visible text.
     * Waits for 3 seconds before selecting to allow dropdown to load.
     *
     * @param cityName The visible text of the city to select.
     * @throws InterruptedException If the thread is interrupted while sleeping.
     */
    public void selectCityByVisibleText(String cityName) {
        Select dropdown = new Select(driver.findElement(dd_selectCity));
        dropdown.selectByVisibleText(cityName);
    }
    
    /**
     * Clicks the Search button (Call To Action).
     */
    public void clickSearchCTA() {
    	driver.findElement(btn_search).click();
    }
    
    /**
     * Selects a room status by clicking the label matching the given roomStatus text.
     * Waits for 5 seconds before clicking to ensure UI is ready.
     *
     * @param roomStatus The room status label text to select.
     * @throws InterruptedException If the thread is interrupted while sleeping.
     */
    public void selectRoomStatus(String roomStatus) throws InterruptedException {
        String roomStatusXpath = "//label[normalize-space(text())='" + roomStatus + "']";
        driver.findElement(By.xpath(roomStatusXpath)).click();
    }
    
    /**
     * Selects a budget category by clicking the label matching the given budget text.
     *
     * @param budget The budget category label text to select.
     */
    public void selectBudget(String budget) {
        String budgetXpath = "//label[normalize-space(text())='" + budget + "']";
        driver.findElement(By.xpath(budgetXpath)).click();
    }
    
    /**
     * Clicks a star rating checkbox identified by its index.
     * 
     * @param index The index number of the star rating checkbox (starting from 0).
     */
    public void clickCheckboxByIndex(int index) {
        String xpath = String.format("//input[@id='ChkStar_%d']", index);
        System.out.println("xpath"+ xpath);
        WebElement checkbox = driver.findElement(By.xpath(xpath));
        checkbox.click();
    }
    
    /**
     * Selects a room category by clicking the label matching the given room category text.
     *
     * @param roomCategory The room category label text to select.
     */
    public void selectRoomCategory(String roomCategory) {
        String roomCategoryXpath = "//label[normalize-space(text())='" + roomCategory + "']";
        driver.findElement(By.xpath(roomCategoryXpath)).click();
    }
    
    /**
     * Selects a location by clicking the label matching the given location text.
     *
     * @param location The location label text to select.
     */
    public void selectLocation(String location) {
        String locationXpath = "//label[normalize-space(text())='" + location + "']";
        driver.findElement(By.xpath(locationXpath)).click();
    }
    
    /**
     * Retrieves the list of all hotel names displayed on the page.
     *
     * @return A List of hotel names as Strings.
     */
    public List<String> getAllHotelNames() {
        List<WebElement> hotelElements = driver.findElements(By.xpath("//div[starts-with(@id, 'rptHotelInfo_') and contains(@id, '_divHotelName')]")); 
        List<String> names = new ArrayList<>();
        for (WebElement element : hotelElements) {
            names.add(element.getText().trim());
        }
        return names;
    }
}
