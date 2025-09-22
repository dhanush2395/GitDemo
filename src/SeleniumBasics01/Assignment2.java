package SeleniumBasics01;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
public class Assignment2 {
	
	static String[] usernamePassword;
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new EdgeDriver();
		WebDriverWait w=new WebDriverWait(driver, Duration.ofSeconds(5));		
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		WebElement student=driver.findElement(By.xpath("//select[@class='form-control']"));
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys(getUsername(driver));
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys(getPassword());
		driver.findElement(By.xpath("//span[text()=' User']")).click();
		w.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='okayBtn']")));
		driver.findElement(By.xpath("//button[@id='okayBtn']")).click();
		Select dropdown = new Select(student);
		dropdown.selectByIndex(1);
		driver.findElement(By.xpath("//input[@id='signInBtn']")).click();
		w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@class='btn btn-info']")));
		List<WebElement> addButtons=driver.findElements(By.xpath("//button[@class='btn btn-info']"));
		
		
		for(WebElement addButton: addButtons) {
			addButton.click();
		}
		
		driver.findElement(By.xpath("//a[contains(@class,'primary')]")).click();
		
	

	}
	public static String getUsername(WebDriver driver) {
		
		String usernamePasswordText=driver.findElement(By.xpath("//p[contains(@class,'center')]")).getText();
		usernamePassword = usernamePasswordText.split(" ");
		String username= usernamePassword[2];
		System.out.println(username);
		return username;
		
				
	}
	public static String getPassword() { 
		
		String password= usernamePassword[6].replaceAll("[\\\\[\\\\](){}]", "");
		System.out.println(password);
		return password;
	}

}
