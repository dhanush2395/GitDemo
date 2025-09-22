package SeleniumBasics01;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Assignmentautosuggest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new EdgeDriver();	
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		driver.findElement(By.xpath("//input[@id='autocomplete']")).sendKeys("Uni");
		Thread.sleep(5000);
		List<WebElement> suggestedCountries = driver.findElements(By.cssSelector(".ui-menu-item div"));
		
		for(WebElement country: suggestedCountries ) {
			System.out.println(country.getText());
			if(country.getText().contains("Kingdom")) {
				country.click();
			}
			}
			
		}
		
	}


