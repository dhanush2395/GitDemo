package SeleniumBasics03;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

public class Calendar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String monthNumber="12";
		String date="23";
		String year="1995";
		String[] expectedDate= {monthNumber, date, year};
				
		WebDriver driver = new EdgeDriver();	
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.findElement(By.xpath("//div[@class='react-date-picker__inputGroup']")).click();
		driver.findElement(By.xpath("//button[@class='react-calendar__navigation__label']")).click();
		driver.findElement(By.xpath("//button[@class='react-calendar__navigation__label']")).click();
		for(int i=0;i<3;i++) {
			driver.findElement(By.xpath("//button[contains(@class,'prev-button')]")).click();
		}
		driver.findElement(By.xpath("//button[text()='"+year+"']")).click();
		driver.findElements(By.xpath("//button[contains(@class,'months')]")).get(Integer.parseInt(monthNumber)-1).click();
		driver.findElement(By.xpath("//abbr[text()='"+date+"']")).click();
		
		List<WebElement> actualDate = driver.findElements(By.xpath("//input[contains(@class,'inputGroup')]"));
		
		for(int j=0;j<actualDate.size(); j++) {
			System.out.println(actualDate.get(j).getAttribute("value"));
			Assert.assertEquals(actualDate.get(j).getAttribute("value"), expectedDate[j]);
		}
		
	}

}
