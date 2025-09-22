package SeleniumBasics03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class E2E {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new EdgeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.cssSelector("input[id*='originStation1']")).click();
		driver.findElement(By.xpath("//a[@value='BLR']")).click();
		//System.out.println(driver.findElement(By.cssSelector("input[id*='ctl00_mainContent_ddl_originStation1_CTXT']")).getAttribute("selectedtext"));
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[contains(@id,'destination')] //a[@value='MAA']")).click();
		//System.out.println(driver.findElement(By.cssSelector("input[id='ctl00_mainContent_ddl_destinationStation1_CTXT']")).getAttribute("selectedtext"));
		driver.findElement(By.cssSelector("div[id='divpaxinfo']")).click();
		Thread.sleep(2000L);
		for(int i=1;i<5;i++) {
			driver.findElement(By.xpath("//span[@id='spanAudlt']/following-sibling::span[text()='+']")).click();
		}
		System.out.println(driver.findElement(By.cssSelector("div#divpaxinfo")).getText());		
		if(driver.findElement(By.xpath("//div[@id='Div1']")).getAttribute("style").contains("0.5")) 
		{
			System.out.println("Its disabled");
		}
		else
		{
			System.out.println("False");
		}
		 driver.findElement(By.xpath("//span[contains(@class,'btn')]/input[@type='submit']")).click();
	}

}
