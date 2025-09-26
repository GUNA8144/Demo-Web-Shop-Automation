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

public class Login {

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
		WebElement login = driver.findElement(By.className("ico-login"));
		login.click();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// enter email id
		WebElement emailid = driver.findElement(By.id("Email"));
		emailid.sendKeys("gunasekaranathiyappan69@gmail.com");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// enter password
		WebElement password = driver.findElement(By.id("Password"));
		password.sendKeys("Guna@123");
		// reminder
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement reminder = driver.findElement(By.id("RememberMe"));
		reminder.click();

		// click login
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement clicklogin = driver.findElement(By.xpath("//input[@class='button-1 login-button']"));
		clicklogin.click();
	}

	@AfterClass
	public void quit() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.quit();

	}
}