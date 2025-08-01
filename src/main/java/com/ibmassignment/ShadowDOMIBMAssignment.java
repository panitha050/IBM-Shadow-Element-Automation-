package com.ibmassignment;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ShadowDOMIBMAssignment {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeOptions chromeoptions=new ChromeOptions();
		chromeoptions.addArguments("--start-maximized");
		
		WebDriver wd=new ChromeDriver(chromeoptions);
		wd.get("https://www.ibm.com/in-en");
		
		By hybridCloudMenuLocator= By.xpath("//c4d-megamenu-top-nav-menu[@menu-label=\"Hybrid Cloud\"]");
		WebElement hybridCloudMenu=wd.findElement(hybridCloudMenuLocator);
		SearchContext hybridCloudMenuShadow=hybridCloudMenu.getShadowRoot();
		By hybridCloudLinkLocator= By.cssSelector("a");
		WebElement hybridCloud=hybridCloudMenuShadow.findElement(hybridCloudLinkLocator);
		hybridCloud.click();
		
		Thread.sleep(3000);
		By ITInfrastructureLocator=By.xpath("//c4d-megamenu-category-heading[@title=\"IT infrastructure\"]");
		WebElement ITInfrastructure = wd.findElement(ITInfrastructureLocator);
		ITInfrastructure.click();
		
		
		
	}

}
