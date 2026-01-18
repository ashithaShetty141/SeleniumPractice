package Framework.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Framework.TestComponents.BaseTest;
import Framework.pageobjectmodel.CartPage;
import Framework.pageobjectmodel.LandingPage;
import Framework.pageobjectmodel.PaymentPage;
import Framework.pageobjectmodel.ProductList;

public class SumitOrder extends BaseTest {

    @Test(dataProvider = "getData")
    public void VerifyAndPlaceOrder( HashMap <String, String> input) {
        // Launch URL & login
        LandingPage landing = new LandingPage(driver);
        landing.goTo();
        //driver.get("https://rahulshettyacademy.com/client/"); // explicit URL
        landing.loginApplication(input.get("email"), input.get("password"));
    
        // Add product to cart
        //String productWanted = "ADIDAS ORIGINAL";
        ProductList productList = new ProductList(driver);
        productList.addProductToCart(input.get("product"));
        productList.goToAddToCartList();
    
        CartPage cartPage = new CartPage(driver);
        Assert.assertTrue(cartPage.VerifyIfExpectedProductIsDisplayed(input.get("product")));
        //cartPage.CheckOutButton();
        
        
    }
    
    
    @DataProvider
    public Object[][] getData() throws IOException {
        // Get the JSON data as a List of HashMaps
        List<HashMap<String, String>> data = getJsonDataToMap("C:\\Users\\ashit\\eclipse-workspace\\SeleniumFrameworkDesgin\\src\\main\\java\\Framework\\resources\\jsonData");
        // Return the data as a 2D Object array
        return new Object[][] {
            { data.get(0) },
            { data.get(1)}
        };
    }
}
