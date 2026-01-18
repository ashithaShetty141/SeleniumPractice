package Framework.pageobjectmodel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Framework.base.AbstractComponent;

public class ConfirmationPage extends AbstractComponent{

WebDriver driver;

	public ConfirmationPage(WebDriver driver) {
		//driver for parent class
		super(driver);
		//giving the driver function out of the the block
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}


	@FindBy(css=".hero-primary")
	WebElement orderPlacedText;

	public String ordered() {
		 return orderPlacedText.getText();
	}

}
