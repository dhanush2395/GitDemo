package SeleniumBasics03;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class OptionScreenshot {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		EdgeOptions options = new EdgeOptions();
		options.setAcceptInsecureCerts(true);
		WebDriver driver = new EdgeDriver(options);	
		driver.get("https://expired.badssl.com/");
		System.out.println(driver.getTitle());
		
		File src =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src,new File("C:/Users/d.vellingiri/Pictures/screenshot.png"));

	}

}
