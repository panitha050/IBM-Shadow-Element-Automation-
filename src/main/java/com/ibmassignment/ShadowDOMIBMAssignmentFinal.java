package com.ibmassignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ShadowDOMIBMAssignmentFinal {

	public static void main(String[] args) {
		
		ChromeOptions chromeoptions=new ChromeOptions();
		chromeoptions.addArguments("--start-maximized");
		
		WebDriver wd=new ChromeDriver(chromeoptions);
		wd.get("https://www.ibm.com/in-en");
		WebDriverWait wait=new WebDriverWait(wd, Duration.ofSeconds(30));
		
		
		By hybridCloudMenuLocator= By.xpath("//c4d-megamenu-top-nav-menu[@menu-label=\"Hybrid Cloud\"]");
		//WebElement hybridCloudMenu=wd.findElement(hybridCloudMenuLocator);
		WebElement hybridCloudMenu=wait.until(ExpectedConditions.visibilityOfElementLocated(hybridCloudMenuLocator));
		
		SearchContext hybridCloudMenuShadow=hybridCloudMenu.getShadowRoot();
		By hybridCloudLinkLocator= By.cssSelector("a");
		WebElement hybridCloud=hybridCloudMenuShadow.findElement(hybridCloudLinkLocator);
		hybridCloud.click();
		
				By ITInfrastructureLocator=By.xpath("//c4d-megamenu-category-heading[@title=\"IT infrastructure\"]");
		//WebElement ITInfrastructure = wd.findElement(ITInfrastructureLocator);
		WebElement ITInfrastructure=wait.until(ExpectedConditions.visibilityOfElementLocated(ITInfrastructureLocator));
		ITInfrastructure.click();
		
		
		
		
	}

}
