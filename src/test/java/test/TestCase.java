package test;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;



public class TestCase {
	
	public static WebDriver driver = null;

	
	 @Test(priority = 1) 
		void StatutoryOverdueCri() throws InterruptedException, IOException
		{
		 
		 WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();		
		
			driver.manage().window().maximize();			//Set window size to maximum.
			driver.get("https://login.teamleaseregtech.com/");		
			
			
			WebDriverWait wait1 = new WebDriverWait(driver, 60);
			Thread.sleep(1000);
			WebElement	uname = driver.findElement(By.xpath("//*[@id='txtemail']"));
			uname.sendKeys("deepali@tlregtech.in");		//Sent username to input box 
			Thread.sleep(500);
			WebElement	pass =driver.findElement(By.xpath("//*[@id='txtpass']"));
			pass.sendKeys("admin#123");	//Sent password to input box
			Thread.sleep(500);
			WebElement	submit = driver.findElement(By.xpath("//input[@name='Submit']"));
			submit.click();
			Thread.sleep(5000);
			WebElement	QALink = driver.findElement(By.linkText("Do not have access to OTP?"));
			
			QALink.click();
			Thread.sleep(5000);
			WebElement	ans1 = driver.findElement(By.xpath("//*[@id='txtAnswer1']"));
			ans1.sendKeys("123");
			Thread.sleep(1000);
			WebElement	ans2 = driver.findElement(By.xpath("//*[@id='txtAnswar2']"));
			
			ans2.sendKeys("123");
			Thread.sleep(2000);
			
			WebElement	validate = driver.findElement(By.xpath("//input[@value='Validate']"));
			validate.click();
			Thread.sleep(3000);
			
			WebElement		comp_img = driver.findElement(By.xpath("//div[@id='dvbtnCompliance']/div[1]/img"));
			
			comp_img.click();
			Thread.sleep(4000);
			try
			{
				WebElement	msg = driver.findElement(By.xpath("//*[@id='divNotification']/div/div/div[1]/button"));

				Thread.sleep(2000);
				if(msg.isDisplayed())	//If Compliance Updation message popped up,
				{
					
					
					wait1.until(ExpectedConditions.elementToBeClickable(msg));
					msg.click();		//then close the message.
					Thread.sleep(4000);
				}
			}
			catch(Exception e)
			{
				
			}
			
			WebElement overdue = driver.findElement(By.id("ContentPlaceHolder1_divOverduePREOcount"));
			
			overdue.click();
			Thread.sleep(4000);
			wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id = 'grid']")));
			Thread.sleep(8000);
			
			List<WebElement>	elementsList = driver.findElements(By.xpath("//*[@class='k-button k-button-icontext ob-overview k-grid-edit2']"));
			elementsList.get(2).click();
			
			Thread.sleep(5000);
			
			
			
		}
	
}
