package companyappiumtest.pageObject.IOS;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import companyappiumtest.utils.IOSActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class HomePage extends IOSActions {
	
public IOSDriver driver;
	
	public HomePage(IOSDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver),this);
	}
	
	@iOSXCUITFindBy(accessibility="Alert Views")
	private WebElement AlertView;
	
	public AlertViews ViewAlertView()
	{
		AlertView.click();
		return new AlertViews(driver);
		
	}

}
