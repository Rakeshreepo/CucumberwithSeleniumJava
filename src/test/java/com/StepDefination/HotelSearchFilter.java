package com.StepDefination;

import org.openqa.selenium.WebDriver;

import com.PageObject.HotelSearchFilterPage;
import com.utils.DriverManager;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import static org.junit.Assert.assertEquals;

import java.time.Duration;
import java.util.List;


public class HotelSearchFilter {
	
	private WebDriver driver;
    private HotelSearchFilterPage filterObject;
    public void setUp() {
        filterObject = new HotelSearchFilterPage(driver);
    }
	
    public HotelSearchFilter() {
        this.driver = DriverManager.getDriver();
        setUp();
    }
    
    @Given("User is already logged in with valid credential and navigate on the Hotel Search page")
    public void user_is_already_logged_in_with_valid_credential_and_navigate_on_the_hotel_search_page() {
		String userName = filterObject.getUserName();
		assertEquals("Hotel title mismatch", "U & I HOLIDAYS", userName);
    }
	
	@Given("User select destination {string}")
	public void user_select_destination(String selectDestination) {
		filterObject.selectCountryByVisibleText(selectDestination);
	}
	@Given("User select City {string}")
	public void user_select_city(String selectCity) throws InterruptedException {
		Thread.sleep(3000);
		filterObject.selectCityByVisibleText(selectCity);
	    
	}
	@Given("Click on Search CTA")
	public void click_on_search_cta() {
		filterObject.clickSearchCTA();
	    
	}
	@When("the user selects room status {string}")
	public void the_user_selects_room_status(String roomStatus) throws InterruptedException {
		Thread.sleep(3000);
		filterObject.selectRoomStatus(roomStatus);
		
	}
	@When("the user selects budget category {string}")
	public void the_user_selects_budget_category(String budget) {
		
		filterObject.selectBudget(budget);
	}
	@When("the user selects star rating {string}")
	public void the_user_selects_star_rating(String ratingIndexStr) {
		int ratingIndex = Integer.parseInt(ratingIndexStr);
		filterObject.clickCheckboxByIndex(ratingIndex);
	}
	@When("the user selects room category {string}")
	public void the_user_selects_room_category(String roomCategory) {
		filterObject.selectRoomCategory(roomCategory);
	}
	@When("the user selects location {string}")
	public void the_user_selects_location(String location) {
		filterObject.selectLocation(location);

	}
	@Then("the search results should display only hotels that satisfy")
	public void the_search_results_should_display_only_hotels_that_satisfy() throws InterruptedException {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    List<String> hotelNames = filterObject.getAllHotelNames();
	    
	    if(hotelNames.isEmpty()) {
		    System.out.println("Hotels are not available during your requested period!");
	    } else {
	    	for (String name : hotelNames) {
	    		System.out.println("Hotel Name as per the applied filter: " + name);
	    	}
	    }
	}

}
