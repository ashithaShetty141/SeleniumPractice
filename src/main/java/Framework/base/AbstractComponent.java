package Framework.base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AbstractComponent {

	WebDriver driver;
	public AbstractComponent(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//button[@routerlink='/dashboard/cart']")
	WebElement ListInCart;

	public void waitForElementToAppear(By findby) {

		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(3));
		//w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		w.until(ExpectedConditions.visibilityOfElementLocated(findby)); //By.cssSelector("#toast-container")
		//as we have by. not as driver. so we use (By findby) in class
	}

	//As we have header common to all the page we land so we can reuse the header for other functionality
	//so we are adding this in the abstract class
	public void goToAddToCartList() {
		//driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']")).click(); ---> convert this into page factory
		ListInCart.click();
	}


	public void waitForElementToDisappear(WebElement ele) {
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(3));
		//w.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".toast-message"))));
		//as we have driver.
		w.until(ExpectedConditions.invisibilityOf(ele));
	}
}
