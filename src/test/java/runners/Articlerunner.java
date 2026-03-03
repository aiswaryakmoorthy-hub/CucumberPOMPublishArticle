package runners;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
		
		features="src//test//resources//features//Article.feature",
		
		glue= {"stepDefs"},
		
		dryRun =false,
		
		monochrome=true,
		
		plugin= {"pretty",
				  "html:test-output/report/HTMLReport.html",  
				  //"rerun:test-output/failedScenarios.txt",
				  "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
				
		         }
				
				
				)
		        
		
		
public class Articlerunner extends AbstractTestNGCucumberTests  {
}
	
	

		
		
		      






