package Framework.pageobjectmodel;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import Framework.base.AbstractComponent;

public class PaymentPage extends AbstractComponent{

	WebDriver driver;

	public PaymentPage(WebDriver driver) {
		//driver for parent class
		super(driver);
		//giving the driver function out of the the block
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//input[@value='4542 9931 9292 2293']")
	WebElement defaultValue;

	@FindBy(xpath="//select[@class='input ddl'][1]")
	WebElement expriyDate1;

	@FindBy(xpath="//select[@class='input ddl'][2]")
	WebElement expriyDate2;

	@FindBy(xpath = "//div[@class='field small'][2] /input")
	WebElement CVVnumber;

	@FindBy(xpath="//div[contains(text(),'Name on Card ')] /following::input[1]")
	WebElement CreditCardName;
	@FindBy(xpath="(//input[@type='text'])[1]")
	WebElement creditCardInput;


	@FindBy(xpath="//input[@placeholder='Select Country']")
	WebElement Country;

	@FindBy(xpath="//button[@type='button'][2]")
	WebElement selectCountry;

	@FindBy(xpath="//a[contains( text(), \"Place Order\")]")
	WebElement placeOrderButton;


	By select = By.xpath("//section[@class='ta-results list-group ng-star-inserted']");

	public void ScrollToElement(WebElement element) {
	    waitForElementToAppear(By.cssSelector("body"));
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView(true);", element);
	}


	public void RemoveDefaultValue(String creditNumber) {
	    creditCardInput.clear();
	    creditCardInput.sendKeys(creditNumber);
	}

	public void ExpriyDateValue() {
		Select dropDown = new Select(expriyDate1);
		dropDown.selectByIndex(7);
		Select dropDown2= new Select(expriyDate2);
		dropDown2.selectByIndex(30);
	}

	public void EnterCVVno(String CVVno) {
		CVVnumber.sendKeys(CVVno);
	}

	public void NameHolder(String CreditCardNameHolder) {
		CreditCardName.sendKeys(CreditCardNameHolder);
	}


	public void selectCountryExpected(String countryName) {
		Actions a = new Actions(driver);
		a.sendKeys(Country, countryName).build().perform();
		waitForElementToAppear(select);//By.xpath("//section[@class='ta-results list-group ng-star-inserted']") convert into
		selectCountry.click();
	}

	public void CompleteOrder(){
		placeOrderButton.click();
	}

	public void ScrollThePage() {
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("window.scrollBy(0, 500)");
	}

}

