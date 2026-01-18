package Framework.Test;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		String productWanted = "ADIDAS ORIGINAL";
		driver.get("https://rahulshettyacademy.com/client/");
		driver.manage().window().maximize();

		//login
		driver.findElement(By.xpath("//input[@id='userEmail']")).sendKeys("ashithashetty555@gmail.com");
		driver.findElement(By.xpath("//input[@id='userPassword']")).sendKeys("$Ashithashetty555");
		driver.findElement(By.xpath("//input[@id='login']")).click();

		//fetch the list of the item present in page
		List <WebElement> products = driver.findElements(By.xpath("//div[@class= 'col-lg-4 col-md-6 col-sm-10 offset-md-0 offset-sm-1 mb-3 ng-star-inserted']"));

		//Use java streams to select the required product
		WebElement selectedProduct = products.stream().filter(product-> product.findElement(By.cssSelector("b")).getText().equals(productWanted))
				.findFirst().orElse(null);

		//add the product to cart
		selectedProduct.findElement(By.xpath(".//button[contains(text(),'Add To Cart')]")).click();

		//pop-up of product is added should be fetched
		//Explicit wait
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(3));
		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		//as the pop-up will be disabled all the other actions will be active
		w.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".toast-message"))));

		driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']")).click();

		//fetch the items present in cart
		List <WebElement> itemsInCart =driver.findElements(By.xpath("//div[@class='cartSection']/h3"));

		//we want to check if condition matches then we use anyMatch instead of filter
		Boolean expectedProduct = itemsInCart.stream().anyMatch(itemInCart-> itemInCart.getText().equalsIgnoreCase(productWanted));
		Assert.assertTrue(expectedProduct);

		//checkout the item
		driver.findElement(By.xpath("//li [@class='totalRow']/button")).click();

		//scroll the page
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,505)");

		//payment
		WebElement inputBox = driver.findElement(By.xpath("//input[@value='4542 9931 9292 2293']"));
		inputBox.clear();  // clears the existing/default value
		inputBox.sendKeys("5678 9874 1234 5070");

		WebElement staticDropdown =	driver.findElement(By.xpath("//select[@class='input ddl'][1]"));
		Select dropDown = new Select(staticDropdown);
		dropDown.selectByIndex(7);


		WebElement staticDropdown2=	driver.findElement(By.xpath("//select[@class='input ddl'][2]"));
		Select dropDown2= new Select(staticDropdown2);
		dropDown2.selectByIndex(30);

		driver.findElement(By.xpath("//div[@class='field small'][2] /input")).sendKeys("158");
		driver.findElement(By.xpath("//div[contains(text(),'Name on Card ')] /following::input[1]")).sendKeys("Ashitha Shetty");
//WebElement place =	driver.findElement(By.xpath("//input[@placeholder='Select Country']"));

//List<WebElement>	options	= driver.findElements(By.xpath("//section[@class='ta-results list-group ng-star-inserted']"));
		Actions a = new Actions(driver);
		a.sendKeys(driver.findElement(By.xpath("//input[@placeholder='Select Country']")), "India").build().perform();
		w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//section[@class='ta-results list-group ng-star-inserted']")));
		driver.findElement(By.xpath("//button[@type='button'][2]")).click();
		driver.findElement(By.xpath("//a[contains( text(), \"Place Order\")]")).click();

		String orderPlaced = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertEquals(orderPlaced,"THANKYOU FOR THE ORDER.");

		driver.close();
	}

}
