package PageObjects;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import TestCase.LoginTest;

public class BasePage {
	
	public static final Logger logger = LogManager.getLogger(BasePage.class);
	WebDriver driver;
	
	public BasePage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

}
