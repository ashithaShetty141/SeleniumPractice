package Framework.Test;

import java.util.HashMap;

import org.testng.Assert;
import org.testng.annotations.Test;

import Framework.TestComponents.BaseTest;
import Framework.pageobjectmodel.CartPage;
import Framework.pageobjectmodel.ConfirmationPage;
import Framework.pageobjectmodel.LandingPage;
import Framework.pageobjectmodel.PaymentPage;
import Framework.pageobjectmodel.ProductList;

public class OrderPayment extends BaseTest {
	
	
	 @Test
	    public void payment() {
	        // Launch URL & login
	        LandingPage landing = new LandingPage(driver);
	        //driver.get("https://rahulshettyacademy.com/client/"); // explicit URL
	        landing.goTo();
	        landing.loginApplication("ashithashetty555@gmail.com", "$Ashithashetty555");
	 
	        // Add product to cart
	        String productWanted = "ADIDAS ORIGINAL";
	        ProductList productList = new ProductList(driver);
	        productList.addProductToCart(productWanted);
	        productList.goToAddToCartList();
	        
	        CartPage cartPage = new CartPage(driver);
	        cartPage.CheckOutButton();
	 
        PaymentPage paymentPage = new PaymentPage(driver);
        paymentPage = new PaymentPage(driver);  // now driver is valid from BaseTest
        paymentPage.ScrollThePage();
        paymentPage.RemoveDefaultValue("5678 9874 1234 5170");
        paymentPage.ExpriyDateValue();
        paymentPage.EnterCVVno("158");
        paymentPage.NameHolder("Ashitha Shetty");
        paymentPage.selectCountryExpected("India");
        paymentPage.CompleteOrder();
        
        ConfirmationPage orderPlaced = new ConfirmationPage(driver);
        String confirmationText = orderPlaced.ordered();
        Assert.assertEquals(confirmationText, "THANKYOU FOR THE ORDER.");
    }
}
