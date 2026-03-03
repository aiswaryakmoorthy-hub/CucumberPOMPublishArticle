package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

public class TestBase //reuasable base class cant run alone -singleton pattern

{

	private static TestBase testBase ;
	private static WebDriver driver;
	
	private TestBase() {
		
		String strbrowser= "chrome";//ideally we pass the browser value as parameter or from config file 
		
		ChromeOptions options =new ChromeOptions();
		options.addArguments("--incognito");
		
		if (strbrowser.equalsIgnoreCase("chrome")) {
			//chrome preferences
			driver=new ChromeDriver(options);
			
			
		}
		
		
		else if (strbrowser.equalsIgnoreCase("edge")){
			
			driver=new EdgeDriver();
			
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().deleteAllCookies();
		
	}
	
	public static void initDriver ()//driver called only once 
	
	{
		
		if (testBase==null) {
			
			testBase=new TestBase();
			
		}
	}
	
	public static WebDriver getDriver() {
		
		return driver;
	}
	
	public static void openUrl(String url) //url will be passed from either config file or as parameter
	{
		
		driver.get(url);
		
	}
	
	public static void teardown() {
		
		if (driver!=null) {
			driver.close();
			driver.quit();
			
		}
		
		testBase=null;
	}
	
	
}
