package SeleniumBasics03;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

public class Scrolling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int sum = 0;
		WebDriver driver = new EdgeDriver();	
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		JavascriptExecutor j = (JavascriptExecutor)driver;
		
		j.executeScript("window.scrollBy(0,500)");
		j.executeScript("document.querySelector('.tableFixHead').scrollTop=5000");
		
		List<WebElement> rowNumbers= driver.findElements(By.xpath("//div[@class='tableFixHead'] //td[4]"));
		
		for(int i=0;i<rowNumbers.size();i++) {
			sum = sum + Integer.parseInt(rowNumbers.get(i).getText());
		}
		System.out.println(sum);
		
		int total =Integer.parseInt(driver.findElement(By.xpath("//div[@class='totalAmount']")).getText().split(":")[1].trim());
		System.out.println(total);
		Assert.assertEquals(sum, total);
	}

}
