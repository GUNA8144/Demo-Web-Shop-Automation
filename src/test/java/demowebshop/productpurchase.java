package demowebshop;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class productpurchase {
	
	public WebDriver driver;

	@BeforeMethod
	public void setUp() {
		
		//set chromeDriver
		WebDriverManager.chromedriver().setup();
		
		//Initialize the chromeDriver
		driver = new ChromeDriver();
		
		//maximized the window
		driver.manage().window().maximize();
		
		//Time duration 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//URL
		driver.get("https://demowebshop.tricentis.com/");
	}

	@Test
	public void testLogin() throws InterruptedException {
		// Search field
		WebElement search = driver.findElement(By.id("small-searchterms"));
		search.sendKeys("Laptop");

		// Click search button
		WebElement clicksearch = driver.findElement(By.xpath("//input[@type='submit'][1]"));
		clicksearch.click();

		// Sort position
		WebElement position = driver.findElement(By.id("products-orderby"));
		Select s = new Select(position);
		s.selectByIndex(3);

		// Display size
		WebElement display = driver.findElement(By.id("products-pagesize"));
		Select D = new Select(display);
		D.selectByIndex(2);

		// View as
		WebElement view = driver.findElement(By.id("products-viewmode"));
		Select V = new Select(view);
		V.selectByIndex(1);

		// Click add to cart
		WebElement addtocart = driver.findElement(By.xpath("//input[@type='button' and @value='Add to cart']"));
		addtocart.click();

		// Shopping cart button
		WebElement shoppingcart = driver.findElement(By.xpath("//span[@class='cart-label'][1]"));
		shoppingcart.click();

		// Terms and condition
		WebElement termscondition = driver.findElement(By.id("termsofservice"));
		termscondition.click();

		// Checkout
		WebElement checkout = driver.findElement(By.id("checkout"));
		checkout.click();

		// Enter email id
		WebElement emailid = driver.findElement(By.id("Email"));
		emailid.sendKeys("gunasekaranathiyappan69@gmail.com");

		// Enter password
		WebElement password = driver.findElement(By.id("Password"));
		password.sendKeys("Guna@123");

		// Remember me check box
		WebElement reminder = driver.findElement(By.id("RememberMe"));
		reminder.click();

		// Click login
		WebElement clicklogin = driver.findElement(By.xpath("//input[@class='button-1 login-button']"));
		clicklogin.click();

		// Again accept terms and checkout after login
		WebElement termscondition01 = driver.findElement(By.id("termsofservice"));
		termscondition01.click();

		// click the check out
		WebElement checkout01 = driver.findElement(By.id("checkout"));
		checkout01.click();
		Thread.sleep(5000);

		// billing address details
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		// company
		WebElement company = driver.findElement(By.id("BillingNewAddress_Company"));
		company.sendKeys("Xmedia solutions");

		// country
		WebElement country = driver.findElement(By.id("BillingNewAddress_CountryId"));
		Select C = new Select(country);
		C.selectByIndex(97);

		// city
		WebElement city = driver.findElement(By.id("BillingNewAddress_City"));
		city.sendKeys("Ambattur");

		// Address 01
		WebElement address01 = driver.findElement(By.id("BillingNewAddress_Address1"));
		address01.sendKeys("11/167 mogappair east ambattur");

		// adress02
		WebElement address02 = driver.findElement(By.id("BillingNewAddress_Address2"));
		address02.sendKeys("11/167 mogappair east ambattur cennain");

		// Zip Code
		WebElement zipcode = driver.findElement(By.id("BillingNewAddress_ZipPostalCode"));
		zipcode.sendKeys("600050");

		// phone number
		WebElement phonenumber = driver.findElement(By.id("BillingNewAddress_PhoneNumber"));
		phonenumber.sendKeys("9994783269");

		// fax number
		WebElement faxnumber = driver.findElement(By.id("BillingNewAddress_FaxNumber"));
		faxnumber.sendKeys("9994783269");

		// click continue
		WebElement continuebutton = driver.findElement(By.xpath("//input [@title='Continue'][1]"));
		continuebutton.click();
		
        // in stock pickup 
		WebElement instock = driver.findElement(By.id("PickUpInStore"));
		instock.click();
		
		//click continue
		WebElement continue3 = driver.findElement(By.xpath("//input[@title='Continue'][1]"));
		continue3.click();
		
		//choose credit card
		WebElement creditcard = driver.findElement(By.id("paymentmethod_3"));
		creditcard.click();
		
		//choose cash on delivery
		WebElement delivery = driver.findElement(By.id("paymentmethod_0"));
		delivery.click();
		
		//click continue
		WebElement continue4 = driver.findElement(By.xpath("//input[@class='button-1 payment-method-next-step-button']"));
		continue4.click();
		
		//click continue
		WebElement continue5 = driver.findElement(By.xpath("//input[@class='button-1 payment-info-next-step-button']"));
		continue5.click();
		
		//click continue
	    WebElement continue6 = driver.findElement(By.xpath("//input[@class='button-1 confirm-order-next-step-button']"));
	    continue6.click();
		
	}

	@AfterClass
	public void quit() {
		
		//Time Duration
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//close and quit
		 driver.close();
		 driver.quit();
	}
}
