package SeleniumBasics02;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class Action {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new EdgeDriver();	
		Actions a = new Actions(driver);
		driver.get("https://www.udemy.com/");
		a.moveToElement(driver.findElement(By.xpath("//span[text()='Explore']"))).build().perform();
		a.moveToElement(driver.findElement(By.xpath("//input[@placeholder='Search for anything']"))).click().keyDown(Keys.SHIFT).sendKeys("hello").doubleClick().build().perform();
		a.moveToElement(driver.findElement(By.xpath("//span[text()='Explore']"))).contextClick().build().perform();
	}

}
