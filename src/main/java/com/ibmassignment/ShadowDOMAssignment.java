package com.ibmassignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ShadowDOMAssignment {

	public static void main(String[] args) {
		
		ChromeOptions chromeoptions=new ChromeOptions();
		chromeoptions.addArguments("--start-maximized");
		
		WebDriver wd=new ChromeDriver(chromeoptions);
		wd.get("https://jatin99.github.io/ShadowDomAssignment/");
		
		By inputTextBoxLocator= By.cssSelector("input#email");
		WebElement inputTextBox=wd.findElement(inputTextBoxLocator);
		inputTextBox.sendKeys("Anitha");
		
		By headerTextLocator=By.cssSelector("div.header");
		WebElement headerText=wd.findElement(headerTextLocator);
		System.out.println(headerText.getText());
		
		By userNameTextBoxLocator=By.cssSelector("input[name='username']");
		WebElement userNameTextBox=wd.findElement(userNameTextBoxLocator);
		userNameTextBox.clear();
		userNameTextBox.sendKeys("123456");
		
		
		
		
	}

}
