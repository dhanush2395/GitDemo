package SeleniumBasics03;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class FirstColumLinks {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new EdgeDriver();	
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println(driver.findElements(By.tagName("a")).size());
		WebElement footerLink = driver.findElement(By.xpath("//div[contains(@class,'footer')]"));
		System.out.println(footerLink.findElements(By.tagName("a")).size());
		WebElement firstColumnLink = driver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
		for(int i = 1;i<firstColumnLink.findElements(By.tagName("li")).size();i++) {
			String clickOnLink = Keys.chord(Keys.CONTROL,Keys.ENTER);
			firstColumnLink.findElements(By.tagName("a")).get(i).sendKeys(clickOnLink);
			Thread.sleep(5000);
		}
		Set<String> windows = driver.getWindowHandles();
		Iterator<String> it = windows.iterator();
		while(it.hasNext()) {
			driver.switchTo().window(it.next());
			System.out.println(driver.getTitle());
			
		}
		
	
	
	}

}
