package SeleniumBasics01;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignmentform  {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
	
		//WebDriver driver = new EdgeDriver();
		WebDriver driver = new ChromeDriver();
		String password=Login.getPassword(driver);
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		WebElement Gender = driver.findElement(By.xpath("//select[@id='exampleFormControlSelect1']"));
		Select dropdown = new Select(Gender);
		driver.findElement(By.xpath("//div[@class='form-group']/input[@name='name']")).sendKeys("Dhanasekaran V");
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("Dhanush@gamil.com");
		driver.findElement(By.xpath("//input[contains(@id,'Password')]")).sendKeys(password);
		driver.findElement(By.xpath("//input[contains(@id,'exampleCheck1')]")).click();
		dropdown.selectByVisibleText("Female");
		driver.findElement(By.xpath("//label[text()='Student']")).click();
		driver.findElement(By.xpath("//input[@name='bday']")).sendKeys("12/12/2012");
		driver.findElement(By.xpath("//input[@value='Submit']")).click();
		System.out.println(driver.findElement(By.cssSelector(".alert-success")).getText());
		driver.quit();
		
		
		
		
		

	}

}
