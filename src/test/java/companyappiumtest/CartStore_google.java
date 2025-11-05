package companyappiumtest;



	import org.testng.annotations.DataProvider;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;

import org.testng.AssertJUnit;
	import org.testng.annotations.Test;
import org.testng.AssertJUnit;
	import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
	import java.net.URI;
	import java.net.URISyntaxException;
	import java.time.Duration;
import java.util.List;
import java.util.Set;

import javax.imageio.IIOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import companyappiumtest.TestUtils.AppiumBase;
import companyappiumtest.pageObject.Android.CartPage;
import companyappiumtest.pageObject.Android.FormPage;
import companyappiumtest.pageObject.Android.ProductsList;
import io.appium.java_client.AppiumBy;
	import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;
	import io.appium.java_client.service.local.AppiumDriverLocalService;
	import io.appium.java_client.service.local.AppiumServiceBuilder;

 	public class CartStore_google extends AppiumBase{

		@Test(dataProvider="GetData",groups={"Smoke"})

		public void FillForm(String name,String country,String gender) throws MalformedURLException, URISyntaxException, InterruptedException{
			/* read froom json
			FillForm(HashMap<String,String>input)
			formpage.setName(input.get(name));
			formpage.selectCountry(input.get(country));
			formpage.setGender(input.get(gender));*/
			//configuredriver();
			//test report
			
			formpage.setName(name);
			formpage.selectCountry(country);
			formpage.setGender(gender);
			
			ProductsList products=formpage.goToShop();
			products.addItemToCart(0);
			products.addItemToCart(0);
			CartPage cart=products.goToCart();
			
			
			
		//	String toastmsg= driver.findElement(By.xpath("(//android.widget.toast)[1]")).getAttribute("name");
		//	Assert.assertEquals(toastmsg, "Please enter your name");
			
			
			/*
			//wait until net page loaded
			WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
			wait.until(ExpectedConditions.attributeContains(driver.findElement(By.id("com.androidsample.generalstore:id/toolbar_title")),"text","Cart"));
			
			
			*/
			AssertJUnit.assertEquals(cart.getPrice(),cart.getActualPrice());
			cart.clickOnTerms();
			cart.chekboxAndProceed();
			
			/*
			//hybrid app-google page
			
			Set<String> contextnames=driver.getContextHandles();
			for(String name:contextnames)
			{
				System.out.println(name);
			}
			
			driver.context("WEBVIEW_com.androidsample.generalstore");

			driver.findElement(By.name("q")).sendKeys("youtube");
			driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
			driver.pressKey(new KeyEvent(AndroidKey.BACK));
			driver.context("NATIVE_APP");
			// tearDown();
			
			*/ 
			//test.fail("test is failed"); //to make it fail
			
			
		}
		@DataProvider
		public Object [][] GetData() throws IOException{
			// to read from json to hash map
			//List <HashMap<String,String>> Data=getJshonData(filepath);
			//return new Object[][]{data.get(0)};
			return new Object[][]{{"ayaadel","Argentina","female"}};
			
			
		
		}
		
	//bs://54a74afefec784350213d4de76b68d1f5e7faaca //browserstack	
}
