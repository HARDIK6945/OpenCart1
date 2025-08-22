package testBase;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;



public class Base {
    public static WebDriver driver;
    public Logger logger;
    public Properties p  = new Properties();
    

    @BeforeClass(groups = {"smoke","regression","master"})
    @Parameters({"os","browser"})
    public void setUp(String os,String browser) throws FileNotFoundException{
        // Logger
    	
        logger = LogManager.getLogger(this.getClass());
        FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
        try {
			p.load(fis);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        if(p.getProperty("EXECUTION_ENV").equalsIgnoreCase("remote")){
        	 DesiredCapabilities capabilities = new DesiredCapabilities();
        	 if(os.equalsIgnoreCase("windows"))
 			{
 				capabilities.setPlatform(Platform.WIN11);
 			}
 			else if (os.equalsIgnoreCase("mac"))
 			{
 				capabilities.setPlatform(Platform.MAC);
 			}
 			else if (os.equalsIgnoreCase("Linux"))
 			{
 				capabilities.setPlatform(Platform.LINUX);
 			}
 			else
 			{
 				System.out.println("No matching os");
 				return;
 			}
 			
 			//browser
 			switch(browser.toLowerCase())
 			{
 			case "chrome": capabilities.setBrowserName("chrome"); break;
 			case "edge": capabilities.setBrowserName("MicrosoftEdge"); break;
 			case "internet": capabilities.setBrowserName("Internet"); break;
 			default: System.out.println("No matching browser"); return;
 			}
 			
 			try {
				driver=new RemoteWebDriver(new URL("http://192.168.29.48:4444/wd/hub"), capabilities);
			} catch (MalformedURLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

        	
        	
        }
        if(p.getProperty("EXECUTION_ENV").equalsIgnoreCase("local")) {
        

        // Setup ChromeDriver
        switch(browser.toLowerCase()) {
        case "chrome": driver = new ChromeDriver();break;
        case "edge": driver = new EdgeDriver();break;
        case "firefox": driver = new FirefoxDriver();break;
        default :System.out.println("invalid browser");return;
    
        }}

       

        // Maximize screen
        driver.manage().window().maximize();

        // Delete all cookies
        driver.manage().deleteAllCookies();

        // Implicit wait 10 seconds
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Navigate to AUT
        driver.get(p.getProperty("baseUrl")); 
    }

    @AfterClass(groups = {"smoke","regression","master"})
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    public static String generateRandomString() {
        return RandomStringUtils.randomAlphanumeric(5);
    }

    public static String generateRandomNumber() {
        return RandomStringUtils.randomNumeric(10);
    }

    public static String generateRandomAlphabet() {
        return RandomStringUtils.randomAlphabetic(5);
    }
    public String captureScreen(String tname) throws IOException {

		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
				
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timeStamp + ".png";
		File targetFile=new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
			
		return targetFilePath;

	}




}
