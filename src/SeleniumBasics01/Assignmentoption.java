package SeleniumBasics01;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignmentoption {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new EdgeDriver();	
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.xpath("//input[@id='checkBoxOption3']")).click();
		String selectedCheckbox = driver.findElement(By.xpath("//div[@id='checkbox-example']/fieldset/label[3]")).getText();
		WebElement saticDropdown = driver.findElement(By.xpath("//select[@id='dropdown-class-example']"));
		Select dropdown = new Select(saticDropdown);
		dropdown.selectByVisibleText(selectedCheckbox);
		driver.findElement(By.xpath("//input[@id='name']")).sendKeys(selectedCheckbox);
		driver.findElement(By.xpath("//input[@id='alertbtn']")).click();
		String alertMessage=driver.switchTo().alert().getText();
		
		if(alertMessage.contains(selectedCheckbox)) {
			System.out.println("Alert message contains " +selectedCheckbox );
		}else {
			System.out.println("Alert message not contains " +selectedCheckbox );
		}
		
		driver.switchTo().alert().accept();
		driver.quit();
			
		
		
		
		
	}

}
