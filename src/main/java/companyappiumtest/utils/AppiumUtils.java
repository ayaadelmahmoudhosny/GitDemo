package companyappiumtest.utils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class AppiumUtils {
	AppiumDriver driver;
	public AppiumDriverLocalService service;
	
	public AppiumDriverLocalService startServer(String IPAddress, int port)
	{
		service = new AppiumServiceBuilder().withAppiumJS(new File("//usr//local//lib//node_modules//appium//build//lib//main.js"))
				.withIPAddress(IPAddress).usingPort(port).build();
			//service.start();
		
		return service;
	}
	public void WaitElementsToAppear(WebElement ele,AppiumDriver driver) {
		//wait until net page loaded
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.attributeContains(ele,"text","Cart"));
		
		
	}
	
	public String GetScreenShot(String TestCaseName,AppiumDriver driver) throws IOException
	{
		File source=driver.getScreenshotAs(OutputType.FILE);
		String path=System.getProperty("user.dir") + "/reports/" + TestCaseName + ".png";
		FileUtils.copyFile(source,new File(path));
		return path;
	}
	/*
	public List <HashMap<String,String>> grtJsonData(String jsonfilepath) throws IOException
	{
		//or inside newfile(jsonfilepath )
		String JsonContent=FileUtils.readFileToString(new File(System.getProperty("user.dir")+"//src//"),StandardCharsets.UTF_8);
		ObjectMapper mapper=new ObjectMapper();
		List <HashMap<String,String>> Data=mapper.readValue(JsonContent, new TypeReference<List <HashMap<String,String>>>(){});
		
		return Data;
		
	}*/
	
}
