package FirstStep;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class SignUp {




	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		System.setProperty ("webdriver.chrome.driver", "C:\\Selenium\\chromedriver_win32\\chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		// Open Browser
		driver.get("https://www.zdeposit.net");
		Thread.sleep(4000);
		// Print title of the page.
		String title = driver.getTitle();
		System.out.println("==="+title);
		
		
		 
		  driver.findElement(By.id("partnerNameTxt")).sendKeys("Bnak");
		  driver.findElement(By.id("fetchPartner")).click();
		// Navigate to BAC
		  driver.navigate().to("http://bankbac.zdeposit.net");
		  // Fill Data
		  driver.findElement(By.id("FirstName")).sendKeys("Arun");
		  Thread.sleep(4000);
		  driver.findElement(By.id("LastName")).sendKeys("Kumar");
		  Thread.sleep(4000);
		  driver.findElement(By.id("Email")).sendKeys("arun151@yopmail.com");
		  Thread.sleep(4000);
		  driver.findElement(By.id("Password")).sendKeys("Test123@");
		  Thread.sleep(4000);
		  driver.findElement(By.id("ConfirmPassword")).sendKeys("Test123@");
		  Thread.sleep(4000);
		  driver.findElement(By.id("TermsAndConditions")).click();
		  
		  Thread.sleep(30000);
	
		  driver.findElement(By.id("signupButton")).click();
		  
	
	
	
	}
	}
	