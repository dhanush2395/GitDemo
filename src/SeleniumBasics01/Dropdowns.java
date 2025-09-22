package SeleniumBasics01;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdowns {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new EdgeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		WebElement staticDropdown = driver.findElement(By.xpath("//select[contains(@id,'Currency')]"));
		Select dropdown = new Select(staticDropdown);
		dropdown.selectByIndex(3);
		System.out.println(dropdown.getFirstSelectedOption().getText());
		dropdown.selectByVisibleText("AED");
		System.out.println(dropdown.getFirstSelectedOption().getText());
		dropdown.selectByValue("INR");
		System.out.println(dropdown.getFirstSelectedOption().getText());
		
		//Updated drop down
		driver.findElement(By.cssSelector("div[id='divpaxinfo']")).click();
		Thread.sleep(2000L);
		for(int i=1;i<5;i++) {
			driver.findElement(By.xpath("//span[@id='spanAudlt']/following-sibling::span[text()='+']")).click();
		}
		System.out.println(driver.findElement(By.cssSelector("div#divpaxinfo")).getText());		
		
		
		//dynamic drop down
		driver.findElement(By.cssSelector("input[id*='originStation1']")).click();
		driver.findElement(By.xpath("//a[@value='BLR']")).click();
		System.out.println(driver.findElement(By.cssSelector("input[id*='ctl00_mainContent_ddl_originStation1_CTXT']")).getAttribute("selectedtext"));
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[contains(@id,'destination')] //a[@value='MAA']")).click();
		System.out.println(driver.findElement(By.cssSelector("input[id='ctl00_mainContent_ddl_destinationStation1_CTXT']")).getAttribute("selectedtext"));
		
		//auto seggestive drop down
		driver.findElement(By.xpath("//input[@id='autosuggest']")).sendKeys("Ind");
		Thread.sleep(2000);
		List<WebElement> options= driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
		
		for(WebElement option :options) {
			if(option.getText().equalsIgnoreCase("India")) {
				option.click();
				break;
				}
		}
		
		driver.quit();
		
		
		

	}

}
