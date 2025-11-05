package companyappiumtest.pageObject.IOS;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import companyappiumtest.utils.IOSActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class AlertViews extends IOSActions {
	
public IOSDriver driver;
	
	public AlertViews(IOSDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver),this);
	}
	
	@iOSXCUITFindBy(iOSClassChain="**/XCUIElementTypeStaticText[`label == \"Text Entry\"`]")
	private WebElement TextEntery;
	@iOSXCUITFindBy(iOSClassChain="**/XCUIElementTypeCell")
	private WebElement message;
	@iOSXCUITFindBy(accessibility="OK")
	private WebElement Ok;
	
	@iOSXCUITFindBy(iOSNsPredicate="type=='XCUIElementTypeStaticText' AND value='Confirm / Cancel'")
	private WebElement ConfirmCancel;
	@iOSXCUITFindBy(iOSNsPredicate="label='Confirm'")
	private WebElement Confirm;
	
	
	public void ClickOnTextEntery()
	{
		TextEntery.click();
	}
	public void TextEnter(String text)
	{
		message.sendKeys(text);
	}
	public void ClickOnOK()
	{
		Ok.click();
	}
	
	
	public void selectConfirmCancel()
	{
		ConfirmCancel.click();
		Confirm.click();
	}

}
