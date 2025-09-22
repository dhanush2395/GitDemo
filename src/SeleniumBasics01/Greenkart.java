package SeleniumBasics01;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Greenkart {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new EdgeDriver();
		//implicit wait
		//driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		//Explicit wait
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(5));
		String[] itemsNeeded= {"Tomato","Potato","Onion","Cashews"};
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		addItems(driver, itemsNeeded);
		driver.findElement(By.xpath("//img[@alt='Cart']")).click();
		driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();
		w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[contains(@placeholder,'promo')]")));
		driver.findElement(By.xpath("//input[contains(@placeholder,'promo')]")).sendKeys("rahulshettyacademy");
		driver.findElement(By.xpath("//button[@class='promoBtn']")).click();
		w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Code applied ..!']")));
		System.out.println(driver.findElement(By.xpath("//span[text()='Code applied ..!']")).getText());
	}
		
		public static void addItems(WebDriver driver, String[] itemsNeeded){
			int j=0;
			List<String> listOfItems = Arrays.asList(itemsNeeded);
			List<WebElement> products=driver.findElements(By.xpath("//h4[@class='product-name']"));
			for (int i=0;i<products.size();i++) {
				String product=products.get(i).getText().split("-")[0].trim();
				if(listOfItems.contains(product)){
					driver.findElements(By.xpath("//div[@class='product-action']")).get(i).click();
					j++;
						if(j==listOfItems.size())	{
							break;
						}
				}
			}
		}
		
	}
