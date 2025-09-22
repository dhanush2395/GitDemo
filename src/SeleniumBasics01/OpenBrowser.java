package SeleniumBasics01;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class OpenBrowser {

	public static void main(String[] args) {
		
		String browserType="Edge";
		WebDriver driver;
		// TODO Auto-generated method stub
		// System.setProperty("webdriver.chrome.driver","C:\\Users\\d.vellingiri\\Documents\\ChromeDriver\\chromedriver.exe");
		// WebDriver driver = new ChromeDriver();
		// driver.get("https://rahulshettyacademy.com/");
		
		//System.setProperty("webdriver.chrome.driver","C:\\Users\\d.vellingiri\\Documents\\EdgeDriver\\msedgedriver.exe");
		//WebDriver driver = new EdgeDriver();
		//WebDriver driver = new ChromeDriver();

		driver=Utilities.DriverFactory.open(browserType);
		driver.get("https://rahulshettyacademy.com/");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		driver.findElement(By.cssSelector("a.theme-btn")).click();
		driver.findElement(By.cssSelector("input#name")).sendKeys("Dhanasekaran V");
		driver.findElement(By.cssSelector("input#email")).sendKeys("Dhanush");
		driver.findElement(By.id("allowMarketingEmails")).click();
		driver.findElement(By.id("otp-login-btn")).click();
		System.out.println(driver.findElement(By.id("my-error-id")).getText());
		/*driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("Dhanush");
		driver.findElement(By.cssSelector("input[id='email']")).clear();
		driver.findElement(By.cssSelector("button[id='otp-login-btn']")).click();
		System.out.println(driver.findElement(By.id("my-error-id")).getText());
		System.out.println(driver.findElement(By.id("my-error-id")).getText());*/
		driver.quit();

	}


}
