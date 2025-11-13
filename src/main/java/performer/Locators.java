package performer;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import login.BasePage;

public class Locators extends BasePage{
	
	private static WebElement Performer;
	private static List<WebElement> elementsList = null;
	
	public static WebElement clickStatutoryOverdue( )		//Method for clicking on Statutory Overdue value
	{
		Performer = getDriver().findElement(By.xpath("(//div[@class='count'])[3]"));
		return Performer;
	}
	
	public static WebElement readPendingReviewStatutory( )	//Method to read Statutory Pending Review
	{
		Performer = getDriver().findElement(By.xpath("(//div[@class='count'])[9]"));
		return Performer;
	}
	
	public static WebElement readTotalItems4( )	//Method to read Statutory Pending Review
	{
		Performer = getDriver().findElement(By.xpath("//span[@class='e-pagecountmsg']"));
		return Performer;
	}
	
	public static List<WebElement> ActionButtons( )
	{
		elementsList = getDriver().findElements(By.xpath("(//img[@alt='Edit'])"));
		return elementsList;
	}
	
	public static WebElement UpdateComplianceStatusArrow( )	//Method to read Statutory Pending Review
	{
		Performer = getDriver().findElement(By.xpath("(//img[@alt='Toggle Arrow'])[4]"));
		return Performer;
	}
	
	public static WebElement fileUploadStatutory( )	//Method to read Statutory Pending Review
	{
		Performer = getDriver().findElement(By.xpath("(//a[@class='browse-icon'][normalize-space()='Browse'])[1]"));
		return Performer;
	}
	
	
	public static WebElement selectDateStatutory( )	//Method to read Statutory Pending Review
	{
		Performer = getDriver().findElement(By.xpath("(//span[@aria-label='select'])[1]"));
		return Performer;
	}
	
	public static WebElement selectDateStatutory11( )	
	{
		Performer = getDriver().findElement(By.xpath("//*[@class='e-cell']"));
		return Performer;
	}
	
	public static WebElement remark( )	
	{
		Performer = getDriver().findElement(By.xpath("//p[normalize-space()='Remarks:']"));
		return Performer;
	}
	
	public static WebElement clickComplianceSubmitAS( )	
	{
		Performer = getDriver().findElement(By.xpath("(//a[normalize-space()='Submit'])[1]"));
		return Performer;
	}
	
	public static WebElement Dashboard( )	
	{
		Performer = getDriver().findElement(By.xpath("(//span[contains(text(),'Dashboard')])[1]"));
		return Performer;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
