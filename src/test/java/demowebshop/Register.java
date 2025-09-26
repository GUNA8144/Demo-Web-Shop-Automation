package demowebshop;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Register {

	public WebDriver driver;

	@BeforeMethod
	public void setUp() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
	}

	@Test
	public void testLogin() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// click the Register
		WebElement register = driver.findElement(By.xpath("//a[@class='ico-register']"));
		register.click();

		// Gender
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement gender = driver.findElement(By.name("Gender"));
		gender.click();

		// First Name
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement firstname = driver.findElement(By.id("FirstName"));
		firstname.sendKeys("Guna");

		// Last name
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement lastname = driver.findElement(By.id("LastName"));
		lastname.sendKeys("A");

		// Email

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement email = driver.findElement(By.id("Email"));
		email.sendKeys("gunasekaranathiyappan69@gmail.com");

		// password
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement Password = driver.findElement(By.name("Password"));
		Password.sendKeys("Guna@123");

		// confirm password
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement confirmPassword = driver.findElement(By.name("ConfirmPassword"));
		confirmPassword.sendKeys("Guna@123");

		// register button
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement Redisterbtn = driver.findElement(By.id("register-button"));
		Redisterbtn.click();
	}

	@AfterClass
	public void quit() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.quit();

	}
}
