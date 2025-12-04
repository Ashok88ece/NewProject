package testBase;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;



import PageObjects.BasePage;


public class BaseClass {
	
	public WebDriver driver;
	public Properties p;
	
	
	
	private static final Logger logger = LogManager.getLogger(BasePage.class);
	
	@BeforeSuite
	
	public void setUp() throws IOException {
		
		System.setProperty("webdriver.chrome.driver","C:\\Selenium\\chromedriver.exe");
		
		//logger.info("Starting WebDriver setup...");
	
		driver = new ChromeDriver();
		
		driver.get("https://www.saucedemo.com/");
		logger.info("WebPage Launched");
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		
		System.out.println("Browser Maximized");
		
	    
		
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        FileReader file= new FileReader("C:/Users/x230/eclipse-workspace/NewProject/properties/config.properties");

	    p = new Properties();
	    
	    p.load(file);
	    
	    logger.info("Credentials Loaded from config File");
	    
	    		
	}
		
	  @AfterSuite
	  
	  public void tearDown() 
	  {
		  driver.quit();
		  
		  logger.info("Webpage Closed using quit operation");
		
	  }
	 
	 
   
}
