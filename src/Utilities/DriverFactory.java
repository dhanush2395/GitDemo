package Utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverFactory {
	
	public static WebDriver open(String browserType) {
		if(browserType.equals("Edge")) {
			return new EdgeDriver();
			
		}
	
		else{
			return new ChromeDriver();
			
		}
	}

}
