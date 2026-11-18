package com.salesforce.pages;

import com.framework.testng.api.base.ProjectSpecificMethods;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.framework.selenium.api.design.Locators;

public class VehicleDataPage extends ProjectSpecificMethods {

	public VehicleDataPage clickAutomobileHeader() {
		click(locateElement(Locators.XPATH, "//a[normalize-space()='Automobile']"), "Click Automobile Header");
		return this;
	}

	public VehicleDataPage selectMake(String make) {
		selectDropDownUsingText(locateElement(Locators.XPATH, "//select[@id='make']"), make, "Select Make");
		return this;
	}

	public VehicleDataPage enterEnginePerformance(String enginePerformance) {
		clearAndType(locateElement(Locators.XPATH, "//input[@id='engineperformance']"), enginePerformance, "Enter Engine Performance");
		return this;
	}

	public VehicleDataPage enterDateOfManufacture(String dateOfManufacture) {
		clearAndType(locateElement(Locators.XPATH, "//input[@id='dateofmanufacture']"), dateOfManufacture, "Enter Date Of Manufacture");
		return this;
	}

	public VehicleDataPage selectNumberOfSeats(String numberOfSeats) {
		selectDropDownUsingIndex(locateElement(Locators.XPATH, "//select[@id='numberofseats']"), Integer.parseInt(numberOfSeats), "Select Number Of Seats");
		return this;
	}

	public VehicleDataPage selectFuelType(String fuelType) {
		selectDropDownUsingText(locateElement(Locators.XPATH, "//select[@id='fuel']"), fuelType, "Select Fuel Type");
		return this;
	}

	public VehicleDataPage enterListPrice(String listPrice) {
		clearAndType(locateElement(Locators.XPATH, "//input[@id='listprice']"), listPrice, "Enter List Price");
		return this;
	}

	public VehicleDataPage enterLicensePlateNumber(String licensePlateNumber) {
		clearAndType(locateElement(Locators.XPATH, "//input[@id='licenseplatenumber']"), licensePlateNumber, "Enter License Plate Number");
		return this;
	}

	public VehicleDataPage enterAnnualMileage(String annualMileage) {
		clearAndType(locateElement(Locators.XPATH, "//input[@id='annualmileage']"), annualMileage, "Enter Annual Mileage");
		return this;
	}

	public VehicleDataPage clickNext() {
		click(locateElement(Locators.XPATH, "//button[@id='nextenterinsurantdata']"), "Click Next");
		return this;
	}
}
