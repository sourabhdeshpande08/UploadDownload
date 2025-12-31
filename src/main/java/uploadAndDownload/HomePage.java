package uploadAndDownload;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class HomePage extends AbstractComponents{
	
	WebDriver driver;
	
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
	
	@FindBy(xpath="(//div[@id='cell-4-undefined'] //div)[2]")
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
		
		Assert.assertEquals(changedParam.getText(), "350"); 
		
		
	}
	
	
	

}
