package companyappiumtest.TestUtils;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import companyappiumtest.pageObject.IOS.HomePage;
import companyappiumtest.utils.AppiumUtils;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class IOSAppiumBase extends AppiumUtils {

	public IOSDriver driver;
	public AppiumDriverLocalService service;
	public HomePage Hpage;
	
	@Test
 
	@BeforeClass
	public void configuredriver() throws MalformedURLException, URISyntaxException{
		
				
//		UiAutomator2Options options = new UiAutomator2Options();
//		options.setDeviceName("Pixel_3_XL"); //emulator
//		options.setApp("//Users//ayaadel//Desktop//ApiDemos-debug.apk");	
		
		
		service=startServer("127.0.0.1",4723);
		
		
		XCUITestOptions	 options = new XCUITestOptions();	
		options.setDeviceName("iPhone 14 Pro");
		options.setApp("/Users/ayaadel/Desktop/UIKitCatalog.app");
		//options.setApp("/Users/ayaadel/Desktop/TestApp 3.app");
		options.setPlatformVersion("16.4");
		//Appium- Webdriver Agent -> IOS Apps.
		options.setWdaLaunchTimeout(Duration.ofSeconds(60));
		//options.setUseNewWDA(true);
		//options.setWdaConnectionTimeout(Duration.ofSeconds(60));
		driver = new IOSDriver(service.getUrl(), options);//new URI("http://127.0.0.1:4723").toURL()
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Hpage= new HomePage(driver);
		
		
	}

	@AfterClass
	public void tearDown() {
		driver.quit();
		service.stop();
	}
	
}
