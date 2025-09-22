package SeleniumBasics02;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

public class AssignmentWindows {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new EdgeDriver();	
		driver.get("http://the-internet.herokuapp.com/");
		driver.findElement(By.linkText("Multiple Windows")).click();
		driver.findElement(By.linkText("Click Here")).click();
		Set<String> windows = driver.getWindowHandles();
		Iterator<String> it=windows.iterator();
		String parentId=it.next();
		String childId=it.next();
		driver.switchTo().window(childId);
		String output1=driver.findElement(By.xpath("//h3[text()='New Window']")).getText();
		Assert.assertEquals(output1, "New Window");
		System.out.println(output1);
		driver.switchTo().window(parentId);
		String output2=driver.findElement(By.xpath("//*[text()='Opening a new window']")).getText();
		Assert.assertEquals(output2, "Opening a new window");
		System.out.println(output2);
		
		
	}

}
