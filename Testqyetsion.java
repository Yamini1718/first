package com.orangehrm.questions;



import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;


	public class Testqyetsion {
		

		    WebDriver driver;

		    @BeforeClass
		    public void setup() {
		        WebDriverManager.chromedriver().setup();
		        driver = new ChromeDriver();
		        driver.manage().window().maximize();
		        driver.get("https://healthapp.yaksha.com/");
		    }

		    @Test
		    public void verifySubStoreModule() throws InterruptedException {
		        // Step 1: Login
		        driver.findElement(By.id("username_id")).sendKeys("admin");  // replace with actual locator
		        driver.findElement(By.id("password")).sendKeys("pass123"); // replace with actual locator
		        driver.findElement(By.id("login")).click(); // replace with actual locator

		        // Step 2: Wait for login success (better use WebDriverWait in real projects)
		        Thread.sleep(3000);

		        // Step 3: Scroll until SubStore module is visible
		        WebElement subStoreElement = driver.findElement(By.xpath("//span[text()='SubStore']"));

		        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", subStoreElement);
		        Thread.sleep(1000);

		        // Step 4: Verify SubStore module is displayed
		        Assert.assertTrue(subStoreElement.isDisplayed(), "SubStore module is not visible!");
		    }

		    @AfterClass
		    public void tearDown() {
		        driver.quit();
		    }
		}
