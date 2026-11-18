package com.salesforce.pages;

import com.framework.testng.api.base.ProjectSpecificMethods;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class InsurantDataPage extends ProjectSpecificMethods {

	public void verifyInsurantDataPageTitle(String expectedPageTitle) {
		verifyTitle(expectedPageTitle, "Verify Insurant Data Page Title");
	}
}
