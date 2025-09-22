package JavaStream;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

public class Sorting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new EdgeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.findElement(By.xpath("//tr/th[1]")).click();
		List<WebElement> actualList = driver.findElements(By.xpath("//tr/td[1]"));
		System.out.println(actualList);
//		List<String> expectedList = actualList.stream().sorted().collect(Collectors.toList());
//		System.out.println(expectedList);
//		Assert.assertTrue(actualList.equals(expectedList));
		List<String> price;
		do {
			List<WebElement> actualList2 = driver.findElements(By.xpath("//tr/td[1]"));
		price = actualList2.stream().filter(s->s.getText().contains("P")).map(s->getPriceValue(s)).collect(Collectors.toList());
		price.forEach(a->System.out.println(a));
		if(price.size()<1) {
			driver.findElement(By.xpath("//a[@aria-label='Next']")).click();
		}
		}while(price.size()<1);
		
	}

	public static String getPriceValue(WebElement s) {
		String priceValue = s.findElement(By.xpath("following-sibling::td[1]")).getText();
		return priceValue;
	
}
}
