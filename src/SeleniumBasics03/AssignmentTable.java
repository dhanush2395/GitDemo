package SeleniumBasics03;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class AssignmentTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new EdgeDriver();	
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		System.out.println(driver.findElements(By.xpath("//div[@class='left-align'] //tr")).size());
		System.out.println(driver.findElements(By.xpath("//div[@class='left-align'] //tr[2] //td")).size());
		List<WebElement> row2=driver.findElements(By.xpath("//div[@class='left-align'] //tr[3] //td"));
		
		for(int i=0;i<row2.size();i++) {
			System.out.println(row2.get(i).getText());
		}
		
	}

}
