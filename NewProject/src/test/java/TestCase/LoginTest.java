package TestCase;

import java.util.List;

import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import PageObjects.LoginPage;
import testBase.BaseClass;

public class LoginTest extends BaseClass {
	private static final Logger logger = LogManager.getLogger(LoginTest.class);
	@Test(priority=0)
	
	public void verify_login() {
		
		LoginPage lp = new LoginPage(driver);
		logger.info("Email Entered");
		lp.setEmail(p.getProperty("email"));
		logger.info("Email Entered");
		lp.setPwd(p.getProperty("password"));
		logger.info("Email Entered");
		lp.login();
		logger.info("Click Login Button");
		String PageTitle = driver.getTitle();
		System.out.println("Home Page Title is : "+PageTitle);
		logger.info("Page Title Printed");
		
		
	}
	
	
	
	@Test(priority=1)
	
	public void productname() {
		
		LoginPage lp = new LoginPage(driver);
		lp.getproductname();
		
		
	}
	
	
	@Test(priority=2)
	
	public void listofproducts() {
		
		
		List<WebElement> products = driver.findElements(By.tagName("a"));
		
		System.out.println("Total Number of Products:"+products.size());
		
		for(WebElement product:products) {
			
			System.err.println(product.getText());
		}
		
	}
	
	
	


}
