package FirstStep;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class login {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty ("webdriver.chrome.driver", "C:\\Selenium\\chromedriver_win32\\chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("http://zdeposit.net");
		Thread.sleep(4000);
		// Print title of the page.
		String title = driver.getTitle();
		System.out.println("==="+title);
		
		 WebElement findElement1 = driver.findElement(By.id("signUpTabs"));
		  findElement1.findElement(By.className("btn-lg")).click();
		
	
		Thread.sleep(400);
		driver.findElement(By.id("SignInEmail")).sendKeys("harsh@yopmail.com");
		Thread.sleep(4000);
		driver.findElement(By.name("SignInPassword")).sendKeys("Test123@");
				
		driver.findElement(By.id("btnLogin")).click();
		
		//driver.close();
	
	

	}

}
