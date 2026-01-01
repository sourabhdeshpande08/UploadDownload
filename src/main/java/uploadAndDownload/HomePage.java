package uploadAndDownload;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class HomePage extends AbstractComponents{
	
	WebDriver driver;
	String colNum;
	String fruitName = "Apple";
	
	public HomePage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(id="downloadButton")
	WebElement downloadBtn;
	
	@FindBy(tagName="header")
	WebElement header;
	
	@FindBy(css="input[type='file']")
	WebElement uploadBtn;
	
	@FindBy(xpath="//div[@class='Toastify__toast-body']")
	WebElement alertMessage;
	
	
	
	
	@FindBy(xpath="//div[text()='Apple']/parent::div/parent::div/div[@id='cell-4-undefined']")
	WebElement changedParam;
	
	
	
	
	
	public void goTo()
	{
		
		driver.get("https://rahulshettyacademy.com/upload-download-test/");
		
	}
	
	public void download() throws InterruptedException
	{
		
		visibleElement(header);
		downloadBtn.click();
		Thread.sleep(2000);
		
		
	}
	
	
	public void upload()
	{
		
		
		uploadBtn.sendKeys("C:/Users/Sayali/Downloads/download.xlsx");
		visibleElement(alertMessage);
		System.out.println(alertMessage.getText());
		
		invisibleElement(alertMessage);
		
		String colNum = driver.findElement(By.xpath("//div[text()='Price']")).getDomAttribute("data-column-id");
		
		String changedParam = driver.findElement(By.xpath("//div[text()='"+fruitName+"']/parent::div/parent::div/div[@id='cell-"+colNum+"-undefined']")).getText();
		
		Assert.assertEquals(changedParam, "400");
		
	}
	
	
	

}
