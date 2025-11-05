package companyappiumtest;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import companyappiumtest.TestUtils.IOSAppiumBase;
import companyappiumtest.pageObject.IOS.AlertViews;
import io.appium.java_client.AppiumBy;

public class IOSBasicTest extends IOSAppiumBase{

	
	@Test
	public void IOSBasicsTest()
	{
		AlertViews alertviews=Hpage.ViewAlertView();
		alertviews.ClickOnTextEntery();
		alertviews.TextEnter("hello");
		alertviews.ClickOnOK();
		alertviews.selectConfirmCancel();


		//System.out.println(driver.findElement(AppiumBy.iOSNsPredicateString("name BEGINSWITH[c] 'A message'")).getText());
		
		//driver.findElement(AppiumBy.iOSNsPredicateString("type=='XCUIElementTypeStaticText' AND value BEGINSWITH[c] 'COnfirm")).click();
		//driver.findElement(AppiumBy.iOSNsPredicateString("type=='XCUIElementTypeStaticText' AND value ENDSWITH[c] 'Cancel")).click();
	}
}