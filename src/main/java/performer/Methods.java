package performer;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;


import login.BasePage;



public class Methods extends BasePage {
	
	public static FileInputStream fis = null;
	public static XSSFWorkbook workbook = null;
	public static XSSFSheet sheet = null;
	private static List<WebElement> checkboxesList = null;				//WebElement list created for selecting action button from multiple action buttons
	private static List<WebElement> elementsList = null;
	private static List<WebElement> elementsList1 = null;

	public static void StatutoryOverdueCri(ExtentTest test) throws InterruptedException
	{
		WebDriverWait wait = new WebDriverWait(getDriver(),(30));
		WebDriverWait wait1 = new WebDriverWait(getDriver(),(60));
		JavascriptExecutor js = (JavascriptExecutor) getDriver() ;
		String string_overdueStatutory = Locators.clickStatutoryOverdue().getText();		//Storing old value of Statutory overdue.
		int	overdueStatutory = Integer.parseInt(string_overdueStatutory);
		String string_reviewStatutory = Locators.readPendingReviewStatutory().getText();	//Storing old value of Pending Review.
		int	reviewStatutory = Integer.parseInt(string_reviewStatutory);
		
		Locators.clickStatutoryOverdue().click();				//Clicking on Statutory overdue.
		Thread.sleep(8000);
		//litigationPerformer.MethodsPOM.progress();
		Thread.sleep(2000);
		wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table[@class='e-table']")));
		Thread.sleep(5000);
		js.executeScript("window.scrollBy(0,2000)"," ");
		
		Thread.sleep(5000);
		Locators.readTotalItems4().click();					//Clicking on total items count
		Thread.sleep(500);
		/*String item = Locators.readTotalItems4().getText();	//Reading total items String value
		String[] bits = item.split(" ");								//Splitting the String
		String compliancesCount = bits[bits.length - 2];				//Getting the second last word (total number of users)
		int count = Integer.parseInt(compliancesCount);
		*/
		String item = Locators.readTotalItems4().getText();  // e.g., "1 of 35 pages(343 items)"
		Pattern pattern = Pattern.compile("\\((\\d+) items\\)");
		Matcher matcher = pattern.matcher(item);

		int count = 0;
		if (matcher.find()) {
		    count = Integer.parseInt(matcher.group(1));
		}

		System.out.println("Compliance Count: " + count);  // Output: 343

		
		if(overdueStatutory == count)
		{
		
			test.log(LogStatus.PASS, "Before Perform :- Total Stautory 'Overdue' Compliance Count in the Grid = "+count+" | Dashboard Stautory 'Overdue' Compliance Count = "+overdueStatutory);
		}
		else
		{
			test.log(LogStatus.FAIL, "Before Perform :- Total  Stautory 'Overdue' Count in the Grid = "+count+" | Dashboard Stautory 'Overdue' Compliance Count = "+overdueStatutory);
		}
		//wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[@class='k-button k-button-icontext ob-overview k-grid-edit2'])[1]")));
	//	wait1.until(ExpectedConditions.elementToBeClickable(By.xpath("(//*[@class='k-button k-button-icontext ob-overview k-grid-edit2'])[1]")));
	//	elementsList = OverduePOM.ActionButtons();
	//	wait.until(ExpectedConditions.elementToBeClickable(elementsList.get(2)));
		Thread.sleep(3000);
		 Actions at = new Actions(getDriver());
		 at.sendKeys(Keys.PAGE_UP).build().perform();
		Thread.sleep(3000);
		elementsList = Locators.ActionButtons();
		elementsList.get(2).click();							//Clicking on Third Action button.
		
		Thread.sleep(1000);
					//Clicking on Statutory overdue.
		Thread.sleep(8000);
	
		Thread.sleep(500);
		js.executeScript("window.scrollBy(0,500)"," ");				//Scrolling down window by 2000 px.
		Locators.UpdateComplianceStatusArrow().click();	
		Thread.sleep(5000);
		try {
		
		wait.until(ExpectedConditions.elementToBeClickable(Locators.fileUploadStatutory()));
		Thread.sleep(3000);
		
		Locators.fileUploadStatutory().click();
	       Thread.sleep(4000);  // Wait for dialog to appear

	        // Specify the file path
	        String filePath = "D:\\Automation File\\Charge.xlsx";
	        StringSelection selection = new StringSelection(filePath);

	        // Copy file path to clipboard
	        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

	        // Use Robot class to paste the file path and press Enter
	        Robot robot = new Robot();
	        
	        // Simulate CTRL + V (Paste)
	        robot.keyPress(KeyEvent.VK_CONTROL);
	        robot.keyPress(KeyEvent.VK_V);
	        robot.keyRelease(KeyEvent.VK_V);
	        robot.keyRelease(KeyEvent.VK_CONTROL);
	        
	        // Press Enter to confirm the upload
         robot.keyPress(KeyEvent.VK_ENTER);
	        robot.keyRelease(KeyEvent.VK_ENTER);

		
		//Locators.fileUploadStatutory().sendKeys("D:\\Automation File\\Charge.xlsx");	//Providing Compliance Documents link
	//	OverduePOM.buttonAddLink().click();						//Clicking on 'Add Link' button of Compliance Documents
		Thread.sleep(2000);
		Thread.sleep(1000);
		js.executeScript("window.scrollBy(0,2500)"," ");				//Scrolling down window by 2000 px.
		
		wait.until(ExpectedConditions.visibilityOf(Locators.selectDateStatutory()));
		Locators.selectDateStatutory().click();	
		Thread.sleep(1000);//Click on the Date text box
		Locators.selectDateStatutory11().click();						//Clicking to get last month
		Thread.sleep(1000);
								//Selecting date - second row and fifth column date from calendar
	/*	
		WebElement ele1 = null;
		WebElement ele2 = null;
		try
		{
			ele1 = OverduePOM.valueSystem();
			ele2 = OverduePOM.valueReturn();
		}
		catch(Exception e)
		{
			
		}
		
		if(ele1 != null)
		{
			Thread.sleep(500);
			OverduePOM.valueSystem().sendKeys("100");					//Sending Value as per System textbox
		}
		if(ele2 != null)
		{
			Thread.sleep(500);
			OverduePOM.valueReturn().sendKeys("50");					//Sending Value as per Return textbox
		}*/
		}catch(Exception e){
			wait.until(ExpectedConditions.elementToBeClickable(Locators.fileUploadStatutory()));
			Thread.sleep(3000);
			Locators.fileUploadStatutory().sendKeys("D:\\Automation File\\Charge.xlsx");
		}
		Thread.sleep(500);
		Locators.remark().click();
		Locators.remark().sendKeys("Automation Testing");			//Sending Remark
		try {
		Thread.sleep(3000);
		Locators.clickComplianceSubmitAS().click();				//Click on Submit button.
		}catch(Exception e) {
			Locators.clickComplianceSubmitAS().click();	
			Thread.sleep(3000);
		}
		Thread.sleep(3000);
		getDriver().switchTo().alert().accept();								//Accepting msg of Successful Submittion.
		Thread.sleep(3000);
		//getDriver().switchTo().parentFrame();								//Switching back to parent frame from iFrame
		Thread.sleep(5000);
		
		Locators.Dashboard().click();						//Clicking on Dashboard link. 
		Thread.sleep(5000);
		wait.until(ExpectedConditions.elementToBeClickable(Locators.clickStatutoryOverdue()));
		
		String string_overdueStatutoryNew = Locators.clickStatutoryOverdue().getText();		//Storing old value of Statutory overdue.
		int	newOverdueStatutory = Integer.parseInt(string_overdueStatutoryNew);
		String string_reviewStatutoryNew = Locators.readPendingReviewStatutory().getText();	//Storing old value of Pending Review.
		int newReviewStatutory = Integer.parseInt(string_reviewStatutoryNew);
		
		if(overdueStatutory > newOverdueStatutory)
		{
			test.log(LogStatus.PASS, "After Perform :- Stautory 'Overdue' count decreased.");
			test.log(LogStatus.PASS, "Old Compliance Count = "+overdueStatutory+" | New Compliance Count = "+newOverdueStatutory);
		}
		else
		{
			test.log(LogStatus.FAIL, "After Perform :- Stautory 'Overdue' count doesn't decreased.");
			test.log(LogStatus.FAIL, "Old Compliance Count = "+overdueStatutory+" | New Compliance Count = "+newOverdueStatutory);
		}
		
		if(newReviewStatutory > reviewStatutory)
		{
			test.log(LogStatus.PASS, "After Perform :- 'Pending for Review' Statutory count increased.");
			test.log(LogStatus.PASS, "Old Compliance Count = "+reviewStatutory+" | New Compliance Count = "+newReviewStatutory);
		}
		else
		{
			test.log(LogStatus.FAIL, "After Perform :- 'Pending for Review' Statutory count doesn't increased.");
			test.log(LogStatus.FAIL, "Old Compliance Count = "+reviewStatutory+" | New Compliance Count = "+newReviewStatutory);
		}
	}


}
