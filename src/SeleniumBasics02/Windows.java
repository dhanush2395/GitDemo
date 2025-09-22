package SeleniumBasics02;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Windows {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new EdgeDriver();	
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.findElement(By.xpath("//a[@class='blinkingText']")).click();
		Set<String> windows=driver.getWindowHandles();
		Iterator<String> it = windows.iterator();
		String parentId =it.next();
		String childId=it.next();
		driver.switchTo().window(childId);
		String emailId = driver.findElement(By.linkText("mentor@rahulshettyacademy.com")).getText();
		driver.switchTo().window(parentId);
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys(emailId);
		
	}

}
