package Helpdesk_flows;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;





public class Helpdeskdetail extends Elements {
	String PVT_ticketid = null;
	String OPC_ticketid = null;
	String TM_ticketid = null;
	String GST_ticketid = null;
	
	public  void Login (WebDriver driver, Map<String, String> dataMap) throws InterruptedException, AWTException {

		driver.get(dataMap.get("UrL"));
		Thread.sleep(2000);
		Username.sendKeys(dataMap.get("Email"));
		Thread.sleep(1000);
		Password.sendKeys(dataMap.get("password"));
		Thread.sleep(1000);
		Signin.click();
		Thread.sleep(5000);
		driver.get("https://crm.vakilsearch.com/tickets");
		Thread.sleep(5000);
		driver.get("https://crm.vakilsearch.com/helpdesk/new_tickets/NjFscW5yTTdZQUFqRmI4Sy58fC45MzY3NjkwMzZiLnx8LsvBiGQeUw68C7Fwc5HS6orDhAdGcNKBY4iNQjMQejgsFOFifqv16TGxA-LOr82nXDbiioOpRkZ5Bd9SkKsfiRs");
	

}
	
	public void New_Ticket_Creation(WebDriver driver, Map<String, String> dataMap) throws InterruptedException, AWTException {
		
		
		Helpdeskdropdown.click();
		Thread.sleep(5000);
		Newticket.click();
		Thread.sleep(7000);
		Ticketorsearch.click();
		Thread.sleep(3000);
		Customerview.FindAndAddElementByJS(driver, "(//input[@class='select2-search__field'])[2]", (dataMap.get("Cmail")));
		Robot robot = new Robot();
		Thread.sleep(5000);
		Ticketorselect.click();
		Thread.sleep(6000);
		Choosecity.click();
		Thread.sleep(5000);
		Cityselect.click();
		Thread.sleep(5000);
		Chooseservice.click();
		Thread.sleep(5000);
		Serviceselect.click();
		Thread.sleep(5000);
		JavascriptExecutor dw6 = (JavascriptExecutor) driver;
		dw6.executeScript("window.scrollBy(0, 300)");
		Thread.sleep(5000);
		Description.click();
		Thread.sleep(3000);
		robot.keyPress(KeyEvent.VK_T);
		robot.keyRelease(KeyEvent.VK_T);
		robot.keyPress(KeyEvent.VK_E);
		robot.keyRelease(KeyEvent.VK_E);
		robot.keyPress(KeyEvent.VK_S);
		robot.keyRelease(KeyEvent.VK_S);
		robot.keyPress(KeyEvent.VK_T);
		robot.keyRelease(KeyEvent.VK_T);
		Thread.sleep(6000);
		CreateSubmit.click();
		Thread.sleep(6000);
		PVT_ticketid = driver.findElement(By.xpath("//div[@class='marginZero']")).getText().substring(1, 8);
		System.out.println("PVT ticket:" + PVT_ticketid);
		Thread.sleep(5000);
						
		
	}
	
	public void Payment_status (WebDriver driver, Map<String, String> dataMap) throws InterruptedException, AWTException {
		
		
		WebDriverWait wait = new WebDriverWait(driver, 30);
		Robot robot = new Robot();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='editBtn']"))).click();
		Thread.sleep(5000);
		PaymentStatusClick.click();
		Thread.sleep(5000);
		Editsearch.sendKeys(dataMap.get("edit_Pstatus"));
		Thread.sleep(5000);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(5000);
        Edit_Update.click();
		
		try {
		Thread.sleep(5000);
		driver.switchTo().alert().accept();
		Thread.sleep(5000);
		}
		catch(Exception a) {
			
			Thread.sleep(5000); 
		}
		
	
		
	}
	
public void assigned_To (WebDriver driver) throws InterruptedException, AWTException {
		
		
		WebDriverWait wait = new WebDriverWait(driver, 30);
		Robot robot = new Robot();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='editBtn']"))).click();
		Thread.sleep(5000);
		AssignedTo.click();
		Thread.sleep(5000);
		Editsearch.sendKeys("Kavitha Tech Team");
		Thread.sleep(5000);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(5000);
        Edit_Update.click();
		
		try {
		Thread.sleep(5000);
		driver.switchTo().alert().accept();
		Thread.sleep(5000);
		}
		catch(Exception a) {
			
			Thread.sleep(5000); 
		}
		
	
		
	}
	
	 public void Agent_dashboard (WebDriver driver)throws InterruptedException, AWTException {
		
		JavascriptExecutor dw29 = (JavascriptExecutor) driver;
		dw29.executeScript("window.scrollBy(0, 800)");
		Thread.sleep(5000);
		String clicklnk5 = Keys.chord(Keys.CONTROL, Keys.ENTER);
		Customerdashabord.sendKeys(clicklnk5);
		Thread.sleep(3000);
		List<String> all38 = new ArrayList<String>(driver.getWindowHandles());
		driver.switchTo().window(all38.get(1));
		Thread.sleep(5000);
//	    Robot robot = new Robot();
//        robot.keyPress(KeyEvent.VK_CONTROL);
//        robot.keyPress(KeyEvent.VK_W);
//        robot.keyRelease(KeyEvent.VK_W);
//        robot.keyRelease(KeyEvent.VK_CONTROL);
//        Thread.sleep(5000);
//        List<String> Tab2 = new ArrayList<String>(driver.getWindowHandles());
//        driver.switchTo().window(Tab2 .get(0));
//        Thread.sleep(5000);
//        JavascriptExecutor dw6 = (JavascriptExecutor) driver;
//		dw6.executeScript("window.scrollBy(0, -1000)");
		
	}
		
		public void PVTCross_sale (WebDriver driver,  Map<String, String> dataMap)throws InterruptedException, AWTException {
			
			Crosssale.click();
			Thread.sleep(5000);
			Cross_salesearch.sendKeys(dataMap.get("PVTService"));
			Thread.sleep(3000);
			Cross_saleselect.click();
			Thread.sleep(5000);
			Cross_salecreate.click();
			Thread.sleep(5000);
			driver.navigate().refresh();
			Thread.sleep(5000);
			Recenttickets.click();
			Thread.sleep(7000);
			Actions action2 = new Actions(driver);
			WebElement findElement2 = driver
					.findElement(By.xpath("(//ul[@class='nav tcktdetails'])[1]/child::li/child::u/child::a"));
			JavascriptExecutor j2 = (JavascriptExecutor) driver;
			j2.executeScript("arguments[0].click();", findElement2);
			Thread.sleep(5000);
			
		}
		
		
		public void OPCCross_sale(WebDriver driver,  Map<String, String> dataMap)throws InterruptedException, AWTException {
			
			Crosssale.click();
			Thread.sleep(5000);
			Cross_salesearch.sendKeys(dataMap.get("OPCService"));
			Thread.sleep(3000);
			Cross_saleselect.click();
			Thread.sleep(5000);
			Cross_salecreate.click();
			Thread.sleep(5000);
			driver.navigate().refresh();
			Thread.sleep(5000);
			Recenttickets.click();
			Thread.sleep(7000);
			Actions action2 = new Actions(driver);
			WebElement findElement2 = driver
					.findElement(By.xpath("(//ul[@class='nav tcktdetails'])[1]/child::li/child::u/child::a"));
			JavascriptExecutor j2 = (JavascriptExecutor) driver;
			j2.executeScript("arguments[0].click();", findElement2);
			Thread.sleep(5000);
			OPC_ticketid = driver.findElement(By.xpath("//div[@class='marginZero']")).getText().substring(1, 8);
			System.out.println("OPC ticket:" + OPC_ticketid);
			Thread.sleep(5000);
			driver.get("https://crm.vakilsearch.com/tickets");
			Thread.sleep(5000);
			
			
		}
		
		public void TMCross_sale (WebDriver driver,  Map<String, String> dataMap)throws InterruptedException, AWTException {
			
			Crosssale.click();
			Thread.sleep(5000);
			Cross_salesearch.sendKeys(dataMap.get("TMService"));
			Thread.sleep(3000);
			TMCross_saleselect.click();
			Thread.sleep(5000);
			Cross_salecreate.click();
			Thread.sleep(5000);
			driver.navigate().refresh();
			Thread.sleep(5000);
			Recenttickets.click();
			Thread.sleep(7000);
			Actions action2 = new Actions(driver);
			WebElement findElement2 = driver
					.findElement(By.xpath("(//ul[@class='nav tcktdetails'])[1]/child::li/child::u/child::a"));
			JavascriptExecutor j2 = (JavascriptExecutor) driver;
			j2.executeScript("arguments[0].click();", findElement2);
			Thread.sleep(5000);
			TM_ticketid = driver.findElement(By.xpath("//div[@class='marginZero']")).getText().substring(1, 8);
			System.out.println("TM ticket:" + TM_ticketid);
			Thread.sleep(5000);
		
			
		}
		
		
           public void GSTCross_sale (WebDriver driver,  Map<String, String> dataMap)throws InterruptedException, AWTException {
			
			Crosssale.click();
			Thread.sleep(5000);
			Cross_salesearch.sendKeys(dataMap.get("GSTService"));
			Thread.sleep(3000);
			Cross_saleselect.click();
			Thread.sleep(5000);
			Cross_salecreate.click();
			Thread.sleep(5000);
			driver.navigate().refresh();
			Thread.sleep(5000);
			Recenttickets.click();
			Thread.sleep(7000);
			Actions action2 = new Actions(driver);
			WebElement findElement2 = driver
					.findElement(By.xpath("(//ul[@class='nav tcktdetails'])[1]/child::li/child::u/child::a"));
			JavascriptExecutor j2 = (JavascriptExecutor) driver;
			j2.executeScript("arguments[0].click();", findElement2);
			Thread.sleep(5000);
			GST_ticketid = driver.findElement(By.xpath("//div[@class='marginZero']")).getText().substring(1, 8);
			System.out.println("GST ticket:" + GST_ticketid);
			Thread.sleep(5000);
		
			
		}
           
           public void PVTTicket_closure (WebDriver driver,  Map<String, String> dataMap)throws InterruptedException, AWTException {
        	   
         
            Robot robot = new Robot();
            WebDriverWait wait = new WebDriverWait(driver, 30);               
       		Thread.sleep(5000);
       		Searchticketid.click();
       		Searchticketid.clear();
       		Searchticketid.sendKeys(PVT_ticketid);
       		Thread.sleep(5000);
       		Searchsubmit.click();
       		Thread.sleep(5000);
       		String clicklnk = Keys.chord(Keys.CONTROL, Keys.ENTER);
       		Ticketclick.sendKeys(clicklnk);
       		Thread.sleep(6000);
       		Set<String> windows = driver.getWindowHandles();
       		for (String window : windows) {
       			driver.switchTo().window(window);
       		}
       		Thread.sleep(6000);
    		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='editBtn']"))).click();
    		Thread.sleep(5000);
    		Requester.click();
    		Thread.sleep(5000);
    		Requestersearch.sendKeys(dataMap.get("Requester"));
    		Thread.sleep(5000);
       		Requestervalue.click();
       		Thread.sleep(5000);
       		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'Paid   No Dues')]"))).click();
			Thread.sleep(3000);
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(text(),'Unpaid')]"))).click();
			Thread.sleep(5000);
    		robot.keyPress(KeyEvent.VK_ENTER);
    		robot.keyRelease(KeyEvent.VK_ENTER);
    		Thread.sleep(5000);
            Edit_Update.click();
    		Thread.sleep(6000);
    		Noupdate.click();
    		Thread.sleep(5000);
    		try {
        		Thread.sleep(5000);
        		driver.switchTo().alert().accept();
        		Thread.sleep(5000);
        		}
        		catch(Exception a) {
        			
        			Thread.sleep(5000); 
        		}
    		driver.navigate().refresh();
    	    Thread.sleep(5000);
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_W);
            robot.keyRelease(KeyEvent.VK_W);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            Thread.sleep(5000);
            List<String> Tab2 = new ArrayList<String>(driver.getWindowHandles());
            driver.switchTo().window(Tab2 .get(0));
        	   
        	   
           }
           
           public void OPCTicket_closure (WebDriver driver,  Map<String, String> dataMap)throws InterruptedException, AWTException {
        	   
               
               Robot robot = new Robot();
               WebDriverWait wait = new WebDriverWait(driver, 30);               
          		Thread.sleep(5000);
          		Searchticketid.click();
          		Searchticketid.clear();
          		Searchticketid.sendKeys(OPC_ticketid);
          		Thread.sleep(5000);
          		Searchsubmit.click();
          		Thread.sleep(5000);
          		String clicklnk = Keys.chord(Keys.CONTROL, Keys.ENTER);
          		Ticketclick.sendKeys(clicklnk);
          		Thread.sleep(6000);
          		Set<String> windows = driver.getWindowHandles();
          		for (String window : windows) {
          			driver.switchTo().window(window);
          		}
          		Thread.sleep(6000);
       		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='editBtn']"))).click();
       		Thread.sleep(5000);
       		Requester.click();
       		Thread.sleep(5000);
       		Requestersearch.sendKeys(dataMap.get("Requester"));
       		Thread.sleep(5000);
       		Requestervalue.click();
       		Thread.sleep(5000);
       		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'Paid   No Dues')]"))).click();
			Thread.sleep(3000);
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(text(),'Unpaid')]"))).click();
			Thread.sleep(5000);
       		robot.keyPress(KeyEvent.VK_ENTER);
       		robot.keyRelease(KeyEvent.VK_ENTER);
       		Thread.sleep(5000);
               Edit_Update.click();
       		Thread.sleep(6000);
       		Noupdate.click();
       		Thread.sleep(5000);
       		try {
           		Thread.sleep(5000);
           		driver.switchTo().alert().accept();
           		Thread.sleep(5000);
           		}
           		catch(Exception a) {
           			
           			Thread.sleep(5000); 
           		}
       		driver.navigate().refresh();
       	    Thread.sleep(5000);
               robot.keyPress(KeyEvent.VK_CONTROL);
               robot.keyPress(KeyEvent.VK_W);
               robot.keyRelease(KeyEvent.VK_W);
               robot.keyRelease(KeyEvent.VK_CONTROL);
               Thread.sleep(5000);
               List<String> Tab2 = new ArrayList<String>(driver.getWindowHandles());
               driver.switchTo().window(Tab2 .get(0));
           	   
           	   
              }
           
           public void TMTicket_closure (WebDriver driver,  Map<String, String> dataMap)throws InterruptedException, AWTException {
        	   
               
               Robot robot = new Robot();
               WebDriverWait wait = new WebDriverWait(driver, 30);               //-------------------------PVT
          		Thread.sleep(5000);
          		Searchticketid.click();
          		Searchticketid.clear();
          		Searchticketid.sendKeys(TM_ticketid);
          		Thread.sleep(5000);
          		Searchsubmit.click();
          		Thread.sleep(5000);
          		String clicklnk = Keys.chord(Keys.CONTROL, Keys.ENTER);
          		Ticketclick.sendKeys(clicklnk);
          		Thread.sleep(6000);
          		Set<String> windows = driver.getWindowHandles();
          		for (String window : windows) {
          			driver.switchTo().window(window);
          		}
          		Thread.sleep(6000);
       		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='editBtn']"))).click();
       		Thread.sleep(5000);
       		Requester.click();
       		Thread.sleep(5000);
       		Requestersearch.sendKeys(dataMap.get("Requester"));
       		Thread.sleep(5000);
       		Requestervalue.click();
       		Thread.sleep(5000);
       		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'Paid   No Dues')]"))).click();
			Thread.sleep(3000);
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(text(),'Unpaid')]"))).click();
			Thread.sleep(5000);
       		robot.keyPress(KeyEvent.VK_ENTER);
       		robot.keyRelease(KeyEvent.VK_ENTER);
       		Thread.sleep(5000);
               Edit_Update.click();
       		Thread.sleep(6000);
       		Noupdate.click();
       		Thread.sleep(5000);
       		try {
           		Thread.sleep(5000);
           		driver.switchTo().alert().accept();
           		Thread.sleep(5000);
           		}
           		catch(Exception a) {
           			
           			Thread.sleep(5000); 
           		}
       		driver.navigate().refresh();
       	    Thread.sleep(5000);
               robot.keyPress(KeyEvent.VK_CONTROL);
               robot.keyPress(KeyEvent.VK_W);
               robot.keyRelease(KeyEvent.VK_W);
               robot.keyRelease(KeyEvent.VK_CONTROL);
               Thread.sleep(5000);
               List<String> Tab2 = new ArrayList<String>(driver.getWindowHandles());
               driver.switchTo().window(Tab2 .get(0));
           	   
           	   
              }
           
           public void GSTTicket_closure (WebDriver driver,  Map<String, String> dataMap)throws InterruptedException, AWTException {
        	   
               
               Robot robot = new Robot();
               WebDriverWait wait = new WebDriverWait(driver, 30);               //-------------------------PVT
          		Thread.sleep(5000);
          		Searchticketid.click();
          		Searchticketid.clear();
          		Searchticketid.sendKeys(GST_ticketid);
          		Thread.sleep(5000);
          		Searchsubmit.click();
          		Thread.sleep(5000);
          		String clicklnk = Keys.chord(Keys.CONTROL, Keys.ENTER);
          		Ticketclick.sendKeys(clicklnk);
          		Thread.sleep(6000);
          		Set<String> windows = driver.getWindowHandles();
          		for (String window : windows) {
          			driver.switchTo().window(window);
          		}
          		Thread.sleep(6000);
       		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='editBtn']"))).click();
       		Thread.sleep(5000);
       		Requester.click();
       		Thread.sleep(5000);
       		Requestersearch.sendKeys(dataMap.get("Requester"));
       		Thread.sleep(5000);
       		Requestervalue.click();
       		Thread.sleep(5000);
       		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'Paid   No Dues')]"))).click();
			Thread.sleep(3000);
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(text(),'Unpaid')]"))).click();
			Thread.sleep(5000);
       		robot.keyPress(KeyEvent.VK_ENTER);
       		robot.keyRelease(KeyEvent.VK_ENTER);
       		Thread.sleep(5000);
            Edit_Update.click();
       		Thread.sleep(6000);
       		Noupdate.click();
       		Thread.sleep(5000);
       		try {
           		Thread.sleep(5000);
           		driver.switchTo().alert().accept();
           		Thread.sleep(5000);
           		}
           		catch(Exception a) {
           			
           			Thread.sleep(5000); 
           		}
       		driver.navigate().refresh();
       	    Thread.sleep(5000);
               robot.keyPress(KeyEvent.VK_CONTROL);
               robot.keyPress(KeyEvent.VK_W);
               robot.keyRelease(KeyEvent.VK_W);
               robot.keyRelease(KeyEvent.VK_CONTROL);
               Thread.sleep(5000);
               List<String> Tab2 = new ArrayList<String>(driver.getWindowHandles());
               driver.switchTo().window(Tab2 .get(0));
           	   
           	   
              }
           
           
           public void GRC_navigation (WebDriver driver)throws InterruptedException, AWTException {
        	   
        	Docuploadlink.click();
       		Thread.sleep(5000);
       		Robot robot = new Robot();
       		robot.keyPress(KeyEvent.VK_CONTROL);
       		robot.keyPress(KeyEvent.VK_T);
       		robot.keyRelease(KeyEvent.VK_T);
       		robot.keyRelease(KeyEvent.VK_CONTROL);
       		Thread.sleep(4000);
       		robot.keyPress(KeyEvent.VK_CONTROL);
       		robot.keyPress(KeyEvent.VK_V);
       		robot.keyRelease(KeyEvent.VK_V);
       		robot.keyRelease(KeyEvent.VK_CONTROL);
       		Thread.sleep(4000);
       		robot.keyPress(KeyEvent.VK_ENTER);
       		robot.keyRelease(KeyEvent.VK_ENTER);
       		Thread.sleep(4000);
       		List<String> all33 = new ArrayList<String>(driver.getWindowHandles());
       		driver.switchTo().window(all33.get(1));
       		Thread.sleep(4000);
        	   
        	   
        	   
           }
           
           public void PVT_AgentDashbaord (WebDriver driver, String Company_name1, String Significance1, String Company_name2, String Significance2, String Business_industry, 
        		  //DIR1
       			String Director1_name , String Director1_Nationality , String Director1_email , String Director1_mobileno , String Director1_Role ,
    			String Director1_Aadhaarfront , String Director1_Aadhaarback , String Director1_PassportsizePh , String Director1_PAN , String Director1_Sign1 , 
    			String Director1_Sign2 , String Director1_Sign3 , String Director1_Bankst , String Director1_EduQualification , String Director1_Placeofbirth , String Director1_Occupation , 
    			String Director1_addr1 , String Director1_addr2 , String Director1_pincode , String Director1_district , String Director1_state , 
    			String Director1_country , String Director1_DurationYr , String Director1_DurationMth ,
        		   //DIR2
    			String Director2_name , String Director2_Nationality , String Director2_email , String Director2_mobileno , String Director2_Role ,
    			String Director2_Aadhaarfront , String Director2_Aadhaarback , String Director2_PassportsizePh , String Director2_PAN , String Director2_Sign1 , 
    			String Director2_Sign2 , String Director2_Sign3 , String Director2_Bankst , String Director2_EduQualification , String Director2_Placeofbirth , String Director2_Occupation , 
    			String Director2_addr1 , String Director2_addr2 , String Director2_pincode , String Director2_district , String Director2_state , 
    			String Director2_country , String Director2_DurationYr , String Director2_DurationMth,
    			//Company
    			String Company_email, String Company_mobile, String Authorized_capital , String Paid_up_capital , String Face_value_share, String No_of_shares, String Company_addr1, 
    			String Company_addr2, String Company_pincode, String Company_locality, String Company_city, String Company_state, String Company_district, String Company_country

        		   
        		   )throws InterruptedException, AWTException {
        	 
        	   WebDriverWait wait = new WebDriverWait(driver, 50);
        	   Robot robot = new Robot();
        	   try {
        		   
        		   //-----------------------------Company Name
        		   
        		   
        		   WebElement BusinessInd = driver.findElement(By.xpath("//select[@name='business_industry']"));
        		   
        		 if(BusinessInd.isDisplayed()) {         		    
        			 selectByVisibleText(driver, "//select[@name='business_industry']", Business_industry);
        			 Thread.sleep(4000);
        			 Customerview.sendStatusToGoogleChat(Business_industry);
        			 Thread.sleep(4000);
        			 System.out.println(Business_industry);
        			 Thread.sleep(5000);	 
        		 }
        		 
        		 
        		 SecondaryActivity.click();
        		 Thread.sleep(5000);
        		 Spicecode.click();
     			robot.keyPress(KeyEvent.VK_TAB);
     			robot.keyRelease(KeyEvent.VK_TAB);
     			Thread.sleep(3000);
     			robot.keyPress(KeyEvent.VK_SPACE);
     			robot.keyRelease(KeyEvent.VK_SPACE);
     			Thread.sleep(3000);
     			robot.keyPress(KeyEvent.VK_ENTER);
            	robot.keyRelease(KeyEvent.VK_ENTER);
            	Thread.sleep(5000);
            	ConfirmBusiness.click();        		 
            	Thread.sleep(5000);
            	
                FindAndAddElementByJS(driver, "//input[@value='"+Company_name1+"']");
                Thread.sleep(3000);
            	WebElement CN1 = driver.findElement(By.xpath("//input[@value='"+Company_name1+"']"));
            	
        		 if(CN1.isDisplayed()) {
        			 Customerview.sendStatusToGoogleChat("Company name 1 =" + Company_name1);
        			 Thread.sleep(4000);
        			 System.out.println("Company name 1 =" + Company_name1);
        			 Thread.sleep(5000);	 
        		 }
        		 
        		 WebElement SGNF1 = driver.findElement(By.xpath("//input[@value='"+Significance1+"']"));
             	
        		 if(SGNF1.isDisplayed()) {
        			 Customerview.sendStatusToGoogleChat("Significance 1 =" + Significance1);
        			 Thread.sleep(4000);
        			 System.out.println("Significance 1 =" + Significance1);
        			 Thread.sleep(5000);	 
        		 } 
        		 
        		 Companynamenext.click();
        		 Thread.sleep(5000);
        		 
        		 WebElement CN2 = driver.findElement(By.xpath("//input[@value='"+Company_name2+"']"));
             	
        		 if(CN2.isDisplayed()) {
        			 Customerview.sendStatusToGoogleChat("Company name 2 =" + Company_name2);
        			 Thread.sleep(4000);
        			 System.out.println("Company name 2 =" + Company_name2);
        			 Thread.sleep(5000);	 
        		 }
        		 
        		 WebElement SGNF2 = driver.findElement(By.xpath("//input[@value='"+Significance2+"']"));
             	
        		 if(SGNF2.isDisplayed()) {
        			 Customerview.sendStatusToGoogleChat("Significance 2 =" + Significance2);
        			 Thread.sleep(4000);
        			 System.out.println("Significance 2 =" + Significance2);
        			 Thread.sleep(5000);	 
        		 } 
        		 
        		 
        		 //alter this
        		 Cname2lock.click();
        		 Thread.sleep(5000);
        		 driver.navigate().refresh();
        		 Thread.sleep(5000);
        		 Companynameprevious.click();
        		 Thread.sleep(5000);
        		 Cname2lock.click();
        		 Thread.sleep(5000);
        		 Companysubmit.click();
        		 Thread.sleep(5000);
        		 
        		 //-------------------------Director/Founder Details - 1
        		 
        		 
        		 Director_FounderDetails.click();
        		 Thread.sleep(5000);
        		 
        		 WebElement DIR1MOB = driver.findElement(By.xpath("//input[@value='"+Director1_mobileno+"']"));
        		 
        		 if(DIR1MOB.isDisplayed()) {
        			 Customerview.sendStatusToGoogleChat(Director1_mobileno);
        			 Thread.sleep(5000);
        		 }
        		 
        		
                 WebElement DIR1EML = driver.findElement(By.xpath("//input[@value='"+Director1_email+"']"));
        		 
        		 if(DIR1EML.isDisplayed()) {
        			 Customerview.sendStatusToGoogleChat(Director1_email);
        			 Thread.sleep(5000);
        		 }
        		 
        		 Contactsubmit.click();
        		 Thread.sleep(5000);
        		 
        		 
        		 WebElement DIR1PASSPH = driver.findElement(By.xpath("//span[text()='"+Director1_PassportsizePh+"']"));
        		 
        		 if(DIR1PASSPH.isDisplayed()) {
        			 Customerview.sendStatusToGoogleChat(Director1_PassportsizePh);
        			 Thread.sleep(5000);
        		 }
        		 
        		 
                 WebElement DIR1PAN = driver.findElement(By.xpath("//span[text()='"+Director1_PAN+"']"));
        		 
        		 if(DIR1PAN.isDisplayed()) {
        			 Customerview.sendStatusToGoogleChat(Director1_PAN);
        			 Thread.sleep(5000);
        		 }
        		 
        		 
                 WebElement DIR1POB = driver.findElement(By.xpath("//span[text()='"+Director1_Placeofbirth+"']"));
        		 
        		 if(DIR1POB.isDisplayed()) {
        			 Customerview.sendStatusToGoogleChat(Director1_Placeofbirth);
        			 Thread.sleep(5000);
        		 }
        		 
        		 
        		 Placeofbirthsubmit.click();
        		 Thread.sleep(5000);
        		 
        		 
        		 
        		 WebElement DIR1PRIMEDUC = driver.findElement(By.xpath("//button[@class='hscroll btn-curvy active' and @value='"+Director1_EduQualification+"' ]"));
        		 
        		 if(DIR1PRIMEDUC.isDisplayed()) {
        			 Customerview.sendStatusToGoogleChat(Director1_EduQualification);
        			 Thread.sleep(5000);
        		 }
        		 
        		 
        		 
                 WebElement DIR1OCCUP = driver.findElement(By.xpath("//button[@class='hscroll btn-curvy active' and @value='"+Director1_Occupation+"' ]"));
        		 
        		 if(DIR1OCCUP.isDisplayed()) {
        			 Customerview.sendStatusToGoogleChat(Director1_Occupation);
        			 Thread.sleep(5000);
        		 }
        		 
        		 
        		 Invoicenumber.sendKeys("VS12312423423");
        		 Thread.sleep(5000);
        		 Invoicenoconfirm.click();
        		 Thread.sleep(5000);
        		 
        		 
                 WebElement DIR1ADDR1 = driver.findElement(By.xpath("//input[@value='"+Director1_addr1+"']"));
        		 
        		 if(DIR1ADDR1.isDisplayed()) {
        			 Customerview.sendStatusToGoogleChat(Director1_addr1);
        			 Thread.sleep(5000);
        		 }
        		 
        		 
                 WebElement DIR1ADDR2 = driver.findElement(By.xpath("//input[@value='"+Director1_addr2+"']"));
        		 
        		 if(DIR1ADDR1.isDisplayed()) {
        			 Customerview.sendStatusToGoogleChat(Director1_addr2);
        			 Thread.sleep(5000);
        		 }
        		 
        		 
                 WebElement DIR1PINCODE = driver.findElement(By.xpath("//input[@value='"+Director1_pincode+"']"));
        		 
        		 if(DIR1PINCODE.isDisplayed()) {
        			 Customerview.sendStatusToGoogleChat(Director1_pincode);
        			 Thread.sleep(5000);
        		 }
        		 
        		
                 WebElement DIR1STATE = driver.findElement(By.xpath("//span[@title='"+Director1_state+"']"));
        		 
        		 if(DIR1STATE.isDisplayed()) {
        			 Customerview.sendStatusToGoogleChat(Director1_state);
        			 Thread.sleep(5000);
        		 } 
        		 
        		 
                 WebElement DIR1DIST = driver.findElement(By.xpath("//span[@title='"+Director1_district+"']"));
        		 
        		 if(DIR1DIST.isDisplayed()) {
        			 Customerview.sendStatusToGoogleChat(Director1_district);
        			 Thread.sleep(5000);
        		 } 
        		 
        		 
                 WebElement DIR1CON = driver.findElement(By.xpath("//span[@title='"+Director1_country+"']"));
        		 
        		 if(DIR1CON.isDisplayed()) {
        			 Customerview.sendStatusToGoogleChat(Director1_country);
        			 Thread.sleep(5000);
        		 }
        		 
        		 
        		 WebElement DIR1YR = driver.findElement(By.xpath("//select[@name='duration_of_stay_years']"));
       		   
         		 if(DIR1YR.isDisplayed()) {         		    
         			 selectByVisibleText(driver, "//select[@name='business_industry']", Director1_DurationYr);
         			 Thread.sleep(4000);
         			 Customerview.sendStatusToGoogleChat(Director1_DurationYr);
         			 Thread.sleep(5000);	 
         		 }
         		 
         		 
                 WebElement DIR1AADHARF = driver.findElement(By.xpath("//span[text()='"+Director1_Aadhaarfront+"']"));
        		 
        		 if(DIR1AADHARF.isDisplayed()) {
        			 Customerview.sendStatusToGoogleChat(Director1_Aadhaarfront);
        			 Thread.sleep(5000);
        		 }
        		 
        		 
                 WebElement DIR1AADHARB = driver.findElement(By.xpath("//span[text()='"+Director1_Aadhaarback+"']"));
        		 
        		 if(DIR1AADHARB.isDisplayed()) {
        			 Customerview.sendStatusToGoogleChat(Director1_Aadhaarback);
        			 Thread.sleep(5000);
        		 }
        		 
        		 
        		 
        		 
        		 
        		 System.out.println(Director1_Nationality);
         
        		   }catch(Exception e) {
        			   
        			   System.out.println(e);
        			   
        		   }
        		   
        		   
           }	   
        	  
          
           
           public void New_CRM_Handovernotes (WebDriver driver)throws InterruptedException, AWTException {
        	   WebDriverWait wait = new WebDriverWait(driver, 30); 
        	   Robot robot = new Robot();
        	driver.get("https://newcrm.vakilsearch.com/login");
       		Thread.sleep(5000);
       		NCRMUsername.sendKeys("dhruboisbd@gmail.com");
       		Thread.sleep(5000);
       		NCRMPassword.sendKeys("Vakil@123");
       		Thread.sleep(5000);
       		NCRMSignin.click();
       		Thread.sleep(5000); 
       		 try {
       			 
       			 Set<String> windows1 = driver.getWindowHandles();
       		        for (String window1 : windows1) {
       		            driver.switchTo().window(window1);
       		        }
       		        Thread.sleep(7000);
       		        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Click to Start Working')]"))).click();
       			 Thread.sleep(5000); 
       			 List<String> switchtab = new ArrayList<String>(driver.getWindowHandles());
       		     driver.switchTo().window(switchtab.get(0));
       		     Thread.sleep(5000);
       		 } catch(Exception e1) {
       			 Thread.sleep(5000);
       		 }
        	   
       		 
       		 
       		JustinBK.click();
    		Thread.sleep(5000);
    		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//ul[@class='ticket-list']")));
    		Ticketsearch.click();
    		Thread.sleep(3000);
    		Ticketsearch.sendKeys("4866659");
    		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//ul[@class='ticket-list']")));
    		Thread.sleep(5000);
    		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//ul[@class='ticket-list']"))).click();
			Thread.sleep(5000);
			
			
			Bluemenu.click();
			Thread.sleep(5000);
			Transferticket.click();
			Thread.sleep(5000);
			Customerview.FindAndAddElementByJS(driver, "//div[contains(text(), 'Select Employee')]//parent::div//following-sibling::div/input", "OPS First Call");
			Thread.sleep(5000);
			robot.keyPress(KeyEvent.VK_ENTER);
       		robot.keyRelease(KeyEvent.VK_ENTER);
       		Thread.sleep(5000);
       		//--------------------Entity info
       		robot.keyPress(KeyEvent.VK_TAB);
			robot.keyRelease(KeyEvent.VK_TAB);
			robot.keyPress(KeyEvent.VK_TAB);
			robot.keyRelease(KeyEvent.VK_TAB);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_SPACE);
			robot.keyRelease(KeyEvent.VK_SPACE);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_ENTER);
       		robot.keyRelease(KeyEvent.VK_ENTER);
       		Thread.sleep(5000);
       		Customerview.clickElementByJS(driver, "//div[contains(text(), 'Ticket Details')]");
       		Thread.sleep(5000);
       		Customerview.FindAndAddElementByJS(driver, "//input[@placeholder='Enter Brand Name']", "Quidich");
       		Thread.sleep(5000);
       		robot.keyPress(KeyEvent.VK_TAB);
			robot.keyRelease(KeyEvent.VK_TAB);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_SPACE);
			robot.keyRelease(KeyEvent.VK_SPACE);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_ENTER);
       		robot.keyRelease(KeyEvent.VK_ENTER);
       		Thread.sleep(5000);
       		Customerview.FindAndAddElementByJS(driver, "//input[@placeholder='Enter No. of Trademark']", "1");
       		//-------Class no
       		Thread.sleep(5000);
       		robot.keyPress(KeyEvent.VK_TAB);
			robot.keyRelease(KeyEvent.VK_TAB);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_SPACE);
			robot.keyRelease(KeyEvent.VK_SPACE);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_ENTER);
       		robot.keyRelease(KeyEvent.VK_ENTER);
       		Thread.sleep(5000);
       		//-----------Payment status
       		robot.keyPress(KeyEvent.VK_TAB);
			robot.keyRelease(KeyEvent.VK_TAB);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_SPACE);
			robot.keyRelease(KeyEvent.VK_SPACE);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_ENTER);
       		robot.keyRelease(KeyEvent.VK_ENTER);
       		Thread.sleep(5000);
       		//---------------------Usage
       		robot.keyPress(KeyEvent.VK_TAB);
			robot.keyRelease(KeyEvent.VK_TAB);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_SPACE);
			robot.keyRelease(KeyEvent.VK_SPACE);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_ENTER);
       		robot.keyRelease(KeyEvent.VK_ENTER);
       		Thread.sleep(5000);
       	    //---------------------Applicant Type
       		robot.keyPress(KeyEvent.VK_TAB);
			robot.keyRelease(KeyEvent.VK_TAB);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_SPACE);
			robot.keyRelease(KeyEvent.VK_SPACE);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_ENTER);
       		robot.keyRelease(KeyEvent.VK_ENTER);
       		Thread.sleep(5000);
       	//---------------------Type of Application
       		robot.keyPress(KeyEvent.VK_TAB);
			robot.keyRelease(KeyEvent.VK_TAB);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_SPACE);
			robot.keyRelease(KeyEvent.VK_SPACE);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_ENTER);
       		robot.keyRelease(KeyEvent.VK_ENTER);
       		Thread.sleep(5000);
       		
       		Transfersubmit.click();
			Thread.sleep(3000);
       		
			
			
			WebElement findtext = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='toast-content']")));
			if(findtext.isDisplayed()) {
				
				Customerview.sendStatusToGoogleChat("Handover notes submitted successfully");
				
			}
       		
           }
           
           public static void selectByVisibleText(WebDriver driver, String xpath,
                   String option) {
               Select sel = new Select(driver.findElement(By.xpath(xpath)));
               sel.selectByVisibleText(option);
               
           }
           
   	    public void FindAndAddElementByJS(final WebDriver driver, String elementPath) {
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        WebElement targetElement = driver.findElement(By.xpath(elementPath));
	        js.executeScript("arguments[0].scrollIntoView(true);", targetElement);
	    } 
	
           


	
}
