package Framework.pageobjectmodel;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Framework.base.AbstractComponent;

public class CartPage extends AbstractComponent{

WebDriver driver;

	public CartPage(WebDriver driver) {
		//driver for parent class
		super(driver);
		//giving the driver function out of the the block
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	//In the cart we are checking if we have expected product added

	//fetch the items present in cart
			//List <WebElement> itemsInCart =driver.findElements(By.xpath("//div[@class='cartSection']/h3"));

	@FindBy(xpath = "//div[@class='cartSection']/h3")
	List <WebElement> itemsInCart;

	//checkout the item
		//driver.findElement(By.xpath("//li [@class='totalRow']/button")).click();

	@FindBy(xpath="//li [@class='totalRow']/button")
	WebElement checkOut;


	public Boolean VerifyIfExpectedProductIsDisplayed(String productWanted) {
		Boolean expectedProduct = itemsInCart.stream().anyMatch(itemInCart-> itemInCart.getText().equalsIgnoreCase(productWanted));
		//Assert.assertTrue(expectedProduct);
		return expectedProduct;
	}

	public void CheckOutButton() {
		checkOut.click();
	}

	public WebDriver goTo() {
		// TODO Auto-generated method stub
		driver.get("https://rahulshettyacademy.com/client/");
		return driver;
	}


}
