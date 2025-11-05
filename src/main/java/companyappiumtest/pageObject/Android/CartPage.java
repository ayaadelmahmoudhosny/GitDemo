package companyappiumtest.pageObject.Android;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import companyappiumtest.utils.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class CartPage extends AndroidActions {
	public AndroidDriver driver;
	
	public CartPage(AndroidDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver),this);
	}
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/productPrice")
	private List <WebElement> productPrices;
	@AndroidFindBy(id="com.androidsample.generalstore:id/totalAmountLbl")
	private WebElement totalPrice;
	@AndroidFindBy(id="com.androidsample.generalstore:id/termsButton")
	private WebElement terms;
	@AndroidFindBy(id="android:id/button1")
	private WebElement acceptterms;
	@AndroidFindBy(className="android.widget.CheckBox")
	private WebElement checkbox;
	@AndroidFindBy(id="com.androidsample.generalstore:id/btnProceed")
	private WebElement proceed;
	
	
	
	public double getPrice()
	{
		int count=productPrices.size();
		System.out.println( count);
		double sumprice=0 ;
		for(int i=0;i<count;i++)
		{
			String amountstr=productPrices.get(i).getText();
			Double price=Double.parseDouble(amountstr.substring(1));
			sumprice=  sumprice+price;
		}
		System.out.println( sumprice);
		return sumprice;
	}
	
	public double getActualPrice()
	{
		String checkprice=totalPrice.getText();
		double actualprice= Double.parseDouble(checkprice.substring(1));
		System.out.println(actualprice);
		return actualprice;
	}
	public void clickOnTerms()
	{
		LongPressAction(terms);
		acceptterms.click();
	}
	public void chekboxAndProceed() throws InterruptedException
	{
		checkbox.click();
		proceed.click();
		Thread.sleep(5000);
	}
}
