package companyappiumtest.utils;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;

public class IOSActions extends AppiumUtils {

	IOSDriver driver;
	public  IOSActions(IOSDriver driver)
	{
		//super(driver);
		this.driver=driver;
	}
	
	
	
	
	public void SwipeAction(WebElement Image, String dir)
	{
		Map<String,Object> params1 = new HashMap<String,Object> ();
		params1.put("direction","left");
		//params1.put("element", ((RemoteWebElement)ele).getId());
		driver.executeScript("mobile:swipe", params1);
	}
	
	public void LongPressAction(WebElement ele) {
		Map<String,Object>press=new HashMap<>();
		press.put("element", ((RemoteWebElement)ele).getId());
		press.put("duration",5);
		driver.executeScript("mobile:touchAndHold", press);
	}
	
	public void ScrollByWeb(WebElement ele)
	{
		Map<String,Object>press=new HashMap<>();
		press.put("element", ((RemoteWebElement)ele).getId());
		press.put("direction","down");
		driver.executeScript("mobile:scroll", press);
	}
	
	
}
