package org.Jul28junit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePagePOJO extends HelperClass{
	public HomePagePOJO() {
		PageFactory.initElements(driver, this);
	}
		//WebElement searchbox = driver.findElement(By.id("twotabsearchtextbox"));
		//driver.findelement=findby--for one ele
		@FindBy(id="twotabsearchtextbox")
		private WebElement searchbox;
		
		@FindAll({
			@FindBy(xpath="//input[@type='submits']"),
			@FindBy(xpath="//input[@value='Go']")
			
		})
		private WebElement searchButton;
		
		@FindBy(xpath="//h2[text()='Results']")
		private WebElement resultText;

		public WebElement getSearchbox() {
			return searchbox;
		}

		public WebElement getSearchBtn() {
			return searchButton;
		}

		public WebElement getResultText() {
			return resultText;
		}

	}


