package uploadAndDownload;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AbstractComponents {
	
	WebDriver driver;
	WebDriverWait wait;
	
	public AbstractComponents(WebDriver driver)
	{
		this.driver=driver;
		wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		
		
	}
	
	
	
	public void visibleElement(WebElement Ele)
	{
		wait.until(ExpectedConditions.visibilityOf(Ele));
		
	}
	
	public void invisibleElement(WebElement Ele)
	{
		wait.until(ExpectedConditions.invisibilityOf(Ele));
		
	}

	public void visibleElement(List<WebElement> Ele)
	{
		wait.until(ExpectedConditions.visibilityOfAllElements(Ele));
		
	}
	
	public void invisibleElement(List<WebElement> Ele)
	{
		wait.until(ExpectedConditions.invisibilityOfAllElements(Ele));
		
	}
	
		
	
}
