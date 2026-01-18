package Framework.pageobjectmodel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Framework.base.AbstractComponent;

public class ProductList extends AbstractComponent{

WebDriver driver;

	public ProductList (WebDriver driver) {
		super(driver);
		//giving the driver function out of the the block
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	//PageFactory
	@FindBy(xpath="//div[@class= 'col-lg-4 col-md-6 col-sm-10 offset-md-0 offset-sm-1 mb-3 ng-star-inserted']")
	List <WebElement> products; //we have more than one item //this are the products present in web-site

	@FindBy(css = ".toast-message")
	WebElement sppiner;

	//when element is not driver. we can't use page factory, so for By. we use this way
	By productList = By.cssSelector("#toast-container");
	By addToCart = By.xpath(".//button[contains(text(),'Add To Cart')]");



	//action mention to get the product list
	public List<WebElement> getProductList() {
		//we need to wait till all the product is displayed, so use action present in abstract class
		waitForElementToAppear(productList);
		return products;
	}



	public WebElement getProductByName(String productWanted) {
		WebElement selectedProduct = getProductList().stream().filter(product-> product.findElement(By.cssSelector("b")).getText().equals(productWanted))
				.findFirst().orElse(null);
		return selectedProduct;
	}



	public void addProductToCart(String productWanted) {
		//xpath is from the selected element not from the driver
		//create one By element for the click button i.e By addToCart = By.xpath(".//button[contains(text(),'Add To Cart')]");
		//then get get the selected item in web-element as we are access from selected item not from driver
		WebElement selectedProduct = getProductByName(productWanted);
		selectedProduct.findElement(addToCart).click();
		waitForElementToAppear(productList);
		//driver.findElement(By.cssSelector(".toast-message")) we can write page factory
		waitForElementToDisappear(sppiner);
	}
	
	
	
	@FindBy(css = "[routerlink*='cart']")
	WebElement cartButton;

	public void goToAddToCartList() {
	    cartButton.click();
	    waitForElementToAppear(By.cssSelector(".cartSection")); // Wait for cart to load
	}

	
	
	
	
	
	
}
