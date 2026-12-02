package baseClass_Test;




import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;



public class BaseClass {
	
	
	
	@BeforeSuite(groups= {"smokeTest","regressionTest"})
	public void configBS() 
	{
		System.out.println("Report Config");
		
	}
	
	@BeforeClass(groups= {"smokeTest","regressionTest"})
	public void configBC() throws Throwable
	{
		
	}
	
	@BeforeMethod(groups= {"smokeTest","regressionTest"})
	public void configBM() throws Throwable {
	
		}	
	
	@AfterMethod(groups= {"smokeTest","regressionTest"})
	public void configAM() {
	
		}
	
	@AfterClass(groups= {"smokeTest","regressionTest"})
	public void configAC()
	{
		
	}
	
	@AfterSuite(groups= {"smokeTest","regressionTest"})
	public void configAS()
	{
		System.out.println("Close DB, Report backUP");
		
	}
	
}

