package Helpdesk_flows;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.ScreenshotException;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.gson.JsonObject;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;


public class Customerview extends Elements {
	
	        //Company details1
			String Company_name1 = null; String Significance1 = null; String Company_name2 = null; String Significance2 =null; String Business_industry = null;
			//Director1 details
			String Director1_name =null; String Director1_Nationality =null; String Director1_email =null; String Director1_mobileno =null; String Director1_Role =null;
			String Director1_Aadhaarfront =null; String Director1_Aadhaarback =null; String Director1_PassportsizePh =null; String Director1_PAN =null; String Director1_Sign1 =null; 
			String Director1_Sign2 =null; String Director1_Sign3 =null; String Director1_Bankst =null; String Director1_EduQualification =null; String Director1_Placeofbirth =null; 
			String Director1_Occupation =null; String Director1_addr1 =null; String Director1_addr2 =null; String Director1_pincode =null; String Director1_district =null;
			String Director1_state =null; String Director1_country =null; String Director1_DurationYr =null; String Director1_DurationMth =null; 
			//Director2 details
			String Director2_name =null; String Director2_Nationality =null; String Director2_email =null; String Director2_mobileno =null; String Director2_Role =null;
			String Director2_Aadhaarfront =null; String Director2_Aadhaarback =null; String Director2_PassportsizePh =null; String Director2_PAN =null; String Director2_Sign1 =null; 
			String Director2_Sign2 =null; String Director2_Sign3 =null; String Director2_Bankst =null; String Director2_EduQualification =null; String Director2_Placeofbirth =null;
			String Director2_Occupation =null;String Director2_addr1 =null; String Director2_addr2 =null; String Director2_pincode =null; String Director2_district =null; String Director2_state =null; 
			String Director2_country =null; String Director2_DurationYr =null; String Director2_DurationMth =null; 
			//Company details2
			String Company_email =null; String Company_mobile =null; String Authorized_capital =null;String Paid_up_capital =null; String Face_value_share =null;  String No_of_shares =null;
			String Company_addr1 =null; String Company_addr2=null; String Company_pincode=null; String Company_locality =null; String Company_city =null; String Company_state =null;
			String Company_district =null; String Company_country =null;
 
	
	
	public void companyname(WebDriver driver) throws InterruptedException {
	
		
		
		driver.get("https://vks.is/Q0EWbim6");
		 System.out.println("Tab name is" + driver.getTitle());
		Thread.sleep(10000);
		PageFactory.initElements(driver, this);
		Thread.sleep(2000);
        comp_names.click();
        Thread.sleep(2000);
        Companyname_1.sendKeys("Mackenzie");
        Thread.sleep(1000);  
        Companyname1_significance.sendKeys("Book");
        Companyname_2.sendKeys("Benzie");
        Companyname2_significance.sendKeys("This is the desired name for the company");
        Thread.sleep(5000);
        Comp_savebutton.click();
        Thread.sleep(10000);
        comp_Business.click();
        Thread.sleep(2000);
        industry_selection.click();
        tm_doc.click();
        comp_submit.click();
        Thread.sleep(5000);
        
	}
	public void Companyname_getvalues(WebDriver driver) throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, 100);
        
        
        
        driver.navigate().back();
        Thread.sleep(5000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='grow'][1]//child::p)[2]")));
        
		WebElement inputField = driver.findElement(By.name("name_1")); 
        Company_name1 = inputField.getAttribute("value"); 
        System.out.println("Input value: " + Company_name1);
        Thread.sleep(5000);
        
        WebElement inputField2 = driver.findElement(By.name("significance_1"));
        Significance1 = inputField2.getAttribute("value");
        System.out.println("Input value: " + Significance1);
        Thread.sleep(5000);
        
        
        WebElement inputField3 = driver.findElement(By.name("name_2")); 
        Company_name2 = inputField3.getAttribute("value"); 
        System.out.println("Input value: " + Company_name2);
        Thread.sleep(5000);
        
        WebElement inputField4 = driver.findElement(By.name("significance_2"));
        Significance2 = inputField4.getAttribute("value");
        System.out.println("Input value: " + Significance2);
        Thread.sleep(5000);
        
        WebElement inputField5 = driver.findElement(By.name("business_objective")); 
        Business_industry = inputField5.getAttribute("value"); 
        System.out.println("Input value: " + Business_industry);
        Thread.sleep(5000);
	
	}
	
	
        public void Directordetails1(WebDriver driver) throws InterruptedException, AWTException {
        	
        	Robot robot = new Robot();
        	WebDriverWait wait = new WebDriverWait(driver, 100);

        	driver.get("https://vks.is/lwwkZaj3");
        	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='grow'][2]//child::p)[2]")));
        	Thread.sleep(10000);
//        	clickElementByJS(driver, "//p[contains(text(),'Next')]");
//			Thread.sleep(5000);


        	
        	clickElementByJS(driver, "(//div[@class='grow'][2]//child::p)[2]");
        	Thread.sleep(5000);
//        	Director_details.click();
//        	clickElementByJS(driver, "//p[contains(text(),'2')])[2]");
//        	Thread.sleep(2000);
        	 robot.keyPress(KeyEvent.VK_TAB);
             robot.keyRelease(KeyEvent.VK_TAB);
             robot.keyPress(KeyEvent.VK_TAB);
             robot.keyRelease(KeyEvent.VK_TAB);
             robot.keyPress(KeyEvent.VK_ENTER);
             robot.keyRelease(KeyEvent.VK_ENTER);
             Thread.sleep(5000);

//        	driver.get("https://vks.is/42q9KoEU");
//        	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='grow'][2]//child::p)[2]")));
//        	Thread.sleep(10000);
//        	Director_details.click();
//        	clickElementByJS(driver, "(//div[@class='grow'][2]//child::p)[2]");

        	
        	 //------------------------------------------------------ Dir1 | step 1 
////        	Director1_filldetails.click();
        	
        	
        	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//p[contains(text(),'Fill Step 1')])[1]"))).click();
        	Thread.sleep(3000);
        	Director_name.sendKeys("RAHUL GUPTA");
        	Thread.sleep(3000);
        	robot.keyPress(KeyEvent.VK_TAB);
    		robot.keyRelease(KeyEvent.VK_TAB);
    		Thread.sleep(3000);
    		robot.keyPress(KeyEvent.VK_SPACE);
    		robot.keyRelease(KeyEvent.VK_SPACE);
    		robot.keyPress(KeyEvent.VK_SPACE);
    		robot.keyRelease(KeyEvent.VK_SPACE);
    		Thread.sleep(3000);
    		Director_email.sendKeys("rahulgupta@yopmail.com");
    		Thread.sleep(3000);
    		Director_mobileno.sendKeys("9111111111");
    		Thread.sleep(3000);
    		Director_role.click();
    		Thread.sleep(3000);
    		robot.keyPress(KeyEvent.VK_ENTER);
    		robot.keyRelease(KeyEvent.VK_ENTER);
    		Thread.sleep(3000);
    		Authorized_signatory.click();
    		Thread.sleep(3000);
    		Submit.click();
    		Thread.sleep(5000);
    		Uploadmyself.click();
    		
    		//------------------------------------------------------ Dir1 | step 2
    		
    		try {
    		Adhaarcard_front.click();
    		Thread.sleep(5000);
			String text1 = "\\\\14.140.167.188\\Vakilsearch\\VakilsearchSmokeTesting\\VSSelfserve\\UploadDocuments\\Adhaarfront.png";

			for (char c : text1.toCharArray()) {
				int keyCode = KeyEvent.getExtendedKeyCodeForChar(c);

				robot.keyPress(keyCode);
				robot.keyRelease(keyCode);

			}
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@alt='target']")));
			
    		} catch(Exception e) {
    			driver.navigate().refresh();
    			Thread.sleep(10000);
    			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@alt='target']")));
    			
    		}
			
			
			try {
			Adhaarcard_back.click();
			Thread.sleep(5000);
			String text2 = "\\\\14.140.167.188\\Vakilsearch\\VakilsearchSmokeTesting\\VSSelfserve\\UploadDocuments\\Adhaarback.png";

			for (char c : text2.toCharArray()) {
				int keyCode = KeyEvent.getExtendedKeyCodeForChar(c);

				robot.keyPress(keyCode);
				robot.keyRelease(keyCode);

			}
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(5000);
			
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//img[@alt='target'])[3]")));
			
			}catch(Exception e) {
				
				driver.navigate().refresh();
    			Thread.sleep(10000);
    			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//img[@alt='target'])[3]")));
				
				
			}
			
			
			
			try {
			Passportsize_photo.click();
			Thread.sleep(5000);
			String text3 = "\\\\14.140.167.188\\Vakilsearch\\VakilsearchSmokeTesting\\VSSelfserve\\UploadDocuments\\Director1_PassportsizePhoto.png";

			for (char c : text3.toCharArray()) {
				int keyCode = KeyEvent.getExtendedKeyCodeForChar(c);

				robot.keyPress(keyCode);
				robot.keyRelease(keyCode);

			}
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(5000);
			
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//img[@alt='target'])[4]")));
			
			}catch(Exception e) {
				
				driver.navigate().refresh();
    			Thread.sleep(10000);
    			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//img[@alt='target'])[4]")));
				
			}
			
			
			Pancard.click();
			Thread.sleep(5000);
			String text4 = "\\\\14.140.167.188\\Vakilsearch\\VakilsearchSmokeTesting\\VSSelfserve\\UploadDocuments\\PAN.jpg";

			for (char c : text4.toCharArray()) {
				int keyCode = KeyEvent.getExtendedKeyCodeForChar(c);

				robot.keyPress(keyCode);
				robot.keyRelease(keyCode);

			}
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(5000);
			
			
			Sign.click();
			Thread.sleep(3000);
			Screenshots take = new Screenshots();
			String screenshotPath = take.takeAndSaveScreenshot(driver);
			Thread.sleep(5000);
			sendStatusToGoogleChat("Scan the QR from the below path and Update the signature: " + screenshotPath);
        
			//Toast message visibility
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='Toastify__toast-body']/child::div[2]/p")));
			Thread.sleep(3000);
			
			
			Bank_statement.click();
			Thread.sleep(5000);
			String text5 = "\\\\14.140.167.188\\Vakilsearch\\VakilsearchSmokeTesting\\VSSelfserve\\UploadDocuments\\BankStatement.pdf";

			for (char c : text5.toCharArray()) {
				int keyCode = KeyEvent.getExtendedKeyCodeForChar(c);

				robot.keyPress(keyCode);
				robot.keyRelease(keyCode);

			}
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(5000);
		
			
			boolean elementpath = isElementPresent(driver, By.xpath("(//img[@alt='target'])[8]"));
			
			
			if(elementpath == true) {
				
				Step2Next.click();
				Thread.sleep(5000);
					
			} else {
				
				driver.navigate().refresh();
				Thread.sleep(10000);
				Step2Next.click();
				Thread.sleep(5000);
				
			}
			
			
    		FindAndAddElementByJS(driver, "//div[contains(text(),'Enter educational qualification')]/following-sibling::div/input", "Primary");
			Thread.sleep(5000);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(2000);
			robot.keyPress(KeyEvent.VK_TAB);
			robot.keyRelease(KeyEvent.VK_TAB);
			Thread.sleep(3000);
			
			
			FindAndAddElementByJS(driver, "//div[contains(text(),'Enter place of birth')]//parent::div//following-sibling::div/input", "Chennai");
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(2000);
			robot.keyPress(KeyEvent.VK_TAB);
			robot.keyRelease(KeyEvent.VK_TAB);
			Thread.sleep(3000);
			
			robot.keyPress(KeyEvent.VK_SPACE);
			robot.keyRelease(KeyEvent.VK_SPACE);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(3000);
			
			
			clickElementByJS(driver, "//input[@id='option-Do you have DSC?-false']//following-sibling::label");
			Thread.sleep(3000);
			
			Step2Next.click();
			Thread.sleep(3000);
			
			//Address from here
			
			FindAndAddElementByJS(driver, "//input[@placeholder='Enter Address Line 1']", "12/65, Jeeva street, Lakhmi nagar");
			Thread.sleep(3000);
			FindAndAddElementByJS(driver, "//input[@placeholder='Enter Address Line 2']", "Pozhichalur");
			Thread.sleep(3000);
			FindAndAddElementByJS(driver, "//input[@placeholder='Enter pin code']", "600075");
			Thread.sleep(8000);
			robot.keyPress(KeyEvent.VK_TAB);
			robot.keyRelease(KeyEvent.VK_TAB);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_SPACE);
			robot.keyRelease(KeyEvent.VK_SPACE);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_DOWN);
			robot.keyRelease(KeyEvent.VK_DOWN);
			robot.keyPress(KeyEvent.VK_DOWN);
			robot.keyRelease(KeyEvent.VK_DOWN);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(5000);

			
			
			robot.keyPress(KeyEvent.VK_TAB);
			robot.keyRelease(KeyEvent.VK_TAB);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_SPACE);
			robot.keyRelease(KeyEvent.VK_SPACE);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_DOWN);
			robot.keyRelease(KeyEvent.VK_DOWN);
			robot.keyPress(KeyEvent.VK_DOWN);
			robot.keyRelease(KeyEvent.VK_DOWN);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(5000);
			Step2Next.click();
			Thread.sleep(5000);
			//--------------to be removed later
			Step2Next.click();
			Thread.sleep(5000);
			Step2Next.click();
			Thread.sleep(5000);
			Step2Next.click();
			Thread.sleep(5000);
			
			
			
			WebElement findtext = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//p[contains(., '100') and contains(., '% Completed')])[1]")));
			if(findtext.isDisplayed()) {
				
				sendStatusToGoogleChat("Director 1 Details Completed");
				Thread.sleep(5000);
			}
			
			
			

			
    		
	}
        
        
        public void Directordetails1_Getvalues(WebDriver driver) throws InterruptedException, AWTException {
        	 Dir1edit.click();
        	 Thread.sleep(5000);
        	 WebElement inputField6 = driver.findElement(By.name("name")); 
             Director1_name = inputField6.getAttribute("value"); 
             System.out.println("Input value: " + Director1_name);
             Thread.sleep(5000);
             
             Director1_Nationality = driver.findElement(By.xpath("(//input[@role='combobox'])[2]//preceding-sibling::div[text()]")).getText();
             Thread.sleep(5000);
             
             WebElement inputField7 = driver.findElement(By.name("email")); 
             Director1_email = inputField7.getAttribute("value"); 
             System.out.println("Input value: " + Director1_email); 
             Thread.sleep(5000);
             
             WebElement inputField8 = driver.findElement(By.name("mobile")); 
             Director1_mobileno = inputField8.getAttribute("value"); 
             System.out.println("Input value: " + Director1_mobileno);
             Thread.sleep(5000);
             
             Director1_Role = driver.findElement(By.xpath("(//input[@role='combobox'])[2]//preceding-sibling::div[text()]")).getText();
             Thread.sleep(5000);
             
            Submit.click();
     		Thread.sleep(5000);
     		
     		Complete_step2.click();
     		Thread.sleep(5000);
     		
     		clickhere.click();
     		Thread.sleep(5000);
     		
     		Director1_Aadhaarfront = driver.findElement(By.xpath("(//div[@class='p-4 space-y-4'])[1]/div/div/p[text()]")).getText();
     		Thread.sleep(5000);
     		Director1_Aadhaarback = driver.findElement(By.xpath("(//div[@class='p-4 space-y-4'])[2]/div/div/p[text()]")).getText();
     		Thread.sleep(5000);
     		Director1_PassportsizePh = driver.findElement(By.xpath("(//div[@class='p-4 space-y-4'])[3]/div/div/p[text()]")).getText();
     		Thread.sleep(5000);
     		Director1_PAN = driver.findElement(By.xpath("(//div[@class='p-4 space-y-4'])[4]/div/div/p[text()]")).getText();
     		Thread.sleep(5000);
     		Director1_Sign1 = driver.findElement(By.xpath("(//div[@class='p-4 space-y-4'])[5]/div/div/p[text()]")).getText();
     		Thread.sleep(5000);
     		Director1_Sign2 = driver.findElement(By.xpath("(//div[@class='p-4 space-y-4'])[6]/div/div/p[text()]")).getText();
     		Thread.sleep(5000);
     		Director1_Sign3 = driver.findElement(By.xpath("(//div[@class='p-4 space-y-4'])[7]/div/div/p[text()]")).getText();
     		Thread.sleep(5000);
     		Director1_Bankst = driver.findElement(By.xpath("(//div[@class='p-4 space-y-4'])[8]/div/div/p[text()]")).getText();
     		Thread.sleep(5000);
             
     		Step2Next.click();
			Thread.sleep(5000);
			
			Director1_EduQualification = driver.findElement(By.xpath("(//div[@class='css-b8d1o4'])[1]/div[text()]")).getText();
			Thread.sleep(5000);
			Director1_Placeofbirth = driver.findElement(By.xpath("(//div[@class='css-b8d1o4'])[2]/div[text()]")).getText();
			Thread.sleep(5000);
			Director1_Occupation = driver.findElement(By.xpath("(//div[@class='css-b8d1o4'])[3]/div[text()]")).getText();
			Thread.sleep(5000);
			
			Step2Next.click();
			Thread.sleep(5000);
			
			 WebElement inputField9 = driver.findElement(By.name("director_addressLine1")); 
             Director1_addr1 = inputField9.getAttribute("value"); 
             System.out.println("Input value: " + Director1_addr1);
             Thread.sleep(5000);
             
             WebElement inputField10 = driver.findElement(By.name("director_addressLine2")); 
             Director1_addr2 = inputField10.getAttribute("value"); 
             System.out.println("Input value: " + Director1_addr2);
             Thread.sleep(5000);
             
             WebElement inputField11 = driver.findElement(By.name("director_pincode")); 
             Director1_pincode = inputField11.getAttribute("value"); 
             System.out.println("Input value: " + Director1_pincode);
             Thread.sleep(5000);
             
             WebElement inputField12 = driver.findElement(By.name("director_district")); 
             Director1_district = inputField12.getAttribute("value"); 
             System.out.println("Input value: " + Director1_district);
             Thread.sleep(5000);
             
             WebElement inputField13 = driver.findElement(By.name("director_state")); 
             Director1_state = inputField13.getAttribute("value"); 
             System.out.println("Input value: " + Director1_state);
             Thread.sleep(5000);
             
             WebElement inputField14 = driver.findElement(By.name("director_country")); 
             Director1_country = inputField14.getAttribute("value"); 
             System.out.println("Input value: " + Director1_country);
             Thread.sleep(5000);
             
             
             Director1_DurationYr =  driver.findElement(By.xpath("(//div[@class='css-b8d1o4'])[1]/div[text()]")).getText();
             Thread.sleep(5000);
             Director1_DurationMth = driver.findElement(By.xpath("(//div[@class='css-b8d1o4'])[2]/div[text()]")).getText();
             Thread.sleep(5000);
             
             Step2Next.click();
 			Thread.sleep(5000);
          
        	
            
        	
        }
        
        
        
        public void Directordetails2(WebDriver driver) throws InterruptedException, AWTException {
        	Robot robot = new Robot();
        	WebDriverWait wait = new WebDriverWait(driver, 100);
        	
        	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//p[contains(text(),'Fill Step 1')])[1]"))).click();
        	Thread.sleep(3000);
        	Director_name.sendKeys("RAMESH CHANDRA");
        	Thread.sleep(3000);
        	robot.keyPress(KeyEvent.VK_TAB);
    		robot.keyRelease(KeyEvent.VK_TAB);
    		Thread.sleep(3000);
    		robot.keyPress(KeyEvent.VK_SPACE);
    		robot.keyRelease(KeyEvent.VK_SPACE);
    		robot.keyPress(KeyEvent.VK_SPACE);
    		robot.keyRelease(KeyEvent.VK_SPACE);
    		Thread.sleep(3000);
    		Director_email.sendKeys("rameshchandra@yopmail.com");
    		Thread.sleep(3000);
    		Director_mobileno.sendKeys("8111111111");
    		Thread.sleep(3000);
    		Director_role.click();
    		Thread.sleep(3000);
    		robot.keyPress(KeyEvent.VK_ENTER);
    		robot.keyRelease(KeyEvent.VK_ENTER);
    		Thread.sleep(3000);
    		Authorized_signatory.click();
    		Thread.sleep(3000);
    		Submit.click();
    		Thread.sleep(5000);
    		Uploadmyself.click();
    		Thread.sleep(7000);
    		
    		//------------------------------------------------------ Dir1 | step 2
    		
    		try {
    		Adhaarcard_front.click();
    		Thread.sleep(5000);
			String text1 = "\\\\14.140.167.188\\Vakilsearch\\VakilsearchSmokeTesting\\VSSelfserve\\UploadDocuments\\Dir2_Adhaarfront.png";

			for (char c : text1.toCharArray()) {
				int keyCode = KeyEvent.getExtendedKeyCodeForChar(c);

				robot.keyPress(keyCode);
				robot.keyRelease(keyCode);

			}
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@alt='target']")));
			
    		} catch(Exception e) {
    			driver.navigate().refresh();
    			Thread.sleep(10000);
    			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@alt='target']")));
    			
    		}
			
			
			try {
			Adhaarcard_back.click();
			Thread.sleep(5000);
			String text2 = "\\\\14.140.167.188\\Vakilsearch\\VakilsearchSmokeTesting\\VSSelfserve\\UploadDocuments\\Dir2_Adhaarback.png";

			for (char c : text2.toCharArray()) {
				int keyCode = KeyEvent.getExtendedKeyCodeForChar(c);

				robot.keyPress(keyCode);
				robot.keyRelease(keyCode);

			}
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(5000);
			
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//img[@alt='target'])[3]")));
			
			}catch(Exception e) {
				
				driver.navigate().refresh();
    			Thread.sleep(10000);
    			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//img[@alt='target'])[3]")));
				
				
			}
			
			
			
			try {
			Passportsize_photo.click();
			Thread.sleep(5000);
			String text3 = "\\\\14.140.167.188\\Vakilsearch\\VakilsearchSmokeTesting\\VSSelfserve\\UploadDocuments\\Dir2_Passportsizephoto.jpg";

			for (char c : text3.toCharArray()) {
				int keyCode = KeyEvent.getExtendedKeyCodeForChar(c);

				robot.keyPress(keyCode);
				robot.keyRelease(keyCode);

			}
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(5000);
			
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//img[@alt='target'])[4]")));
			
			}catch(Exception e) {
				
				driver.navigate().refresh();
    			Thread.sleep(10000);
    			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//img[@alt='target'])[4]")));
				
			}
			
			
			Pancard.click();
			Thread.sleep(5000);
			String text4 = "\\\\14.140.167.188\\Vakilsearch\\VakilsearchSmokeTesting\\VSSelfserve\\UploadDocuments\\Dir2_PAN.jpg";

			for (char c : text4.toCharArray()) {
				int keyCode = KeyEvent.getExtendedKeyCodeForChar(c);

				robot.keyPress(keyCode);
				robot.keyRelease(keyCode);

			}
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(5000);
			
			
			Sign.click();
			Thread.sleep(3000);
			Screenshots take = new Screenshots();
			String screenshotPath = take.takeAndSaveScreenshot(driver);
			Thread.sleep(5000);
			sendStatusToGoogleChat("Scan the QR from the below path and Update the signature: " + screenshotPath);
        
			//Toast message visibility
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='Toastify__toast-body']/child::div[2]/p")));
			Thread.sleep(3000);
			
			
			Bank_statement.click();
			Thread.sleep(5000);
			String text5 = "\\\\14.140.167.188\\Vakilsearch\\VakilsearchSmokeTesting\\VSSelfserve\\UploadDocuments\\Dir2_BankStatement.pdf";

			for (char c : text5.toCharArray()) {
				int keyCode = KeyEvent.getExtendedKeyCodeForChar(c);

				robot.keyPress(keyCode);
				robot.keyRelease(keyCode);

			}
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(5000);
		
			
			boolean elementpath = isElementPresent(driver, By.xpath("(//img[@alt='target'])[8]"));
			
			
			if(elementpath == true) {
				
				Step2Next.click();
				Thread.sleep(5000);
					
			} else {
				
				driver.navigate().refresh();
				Thread.sleep(10000);
				clickElementByJS(driver, "//p[contains(text(),'Next')]");
				Thread.sleep(5000);
				
			}
			
			
    		FindAndAddElementByJS(driver, "//div[contains(text(),'Enter educational qualification')]/following-sibling::div/input", "Primary");
			Thread.sleep(5000);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(2000);
			robot.keyPress(KeyEvent.VK_TAB);
			robot.keyRelease(KeyEvent.VK_TAB);
			Thread.sleep(3000);
			
			
			FindAndAddElementByJS(driver, "//div[contains(text(),'Enter place of birth')]//parent::div//following-sibling::div/input", "Madurai");
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(2000);
			robot.keyPress(KeyEvent.VK_TAB);
			robot.keyRelease(KeyEvent.VK_TAB);
			Thread.sleep(3000);
			
			robot.keyPress(KeyEvent.VK_SPACE);
			robot.keyRelease(KeyEvent.VK_SPACE);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(3000);
			
			
			clickElementByJS(driver, "//input[@id='option-Do you have DSC?-false']//following-sibling::label");
			Thread.sleep(3000);
			
			Step2Next.click();
			Thread.sleep(3000);
			
			//Address from here
			
			FindAndAddElementByJS(driver, "//input[@placeholder='Enter Address Line 1']", "14th Street, Micheal nagar");
			Thread.sleep(3000);
			FindAndAddElementByJS(driver, "//input[@placeholder='Enter Address Line 2']", "Teynampet");
			Thread.sleep(3000);
			FindAndAddElementByJS(driver, "//input[@placeholder='Enter pin code']", "600018");
			Thread.sleep(8000);
			robot.keyPress(KeyEvent.VK_TAB);
			robot.keyRelease(KeyEvent.VK_TAB);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_SPACE);
			robot.keyRelease(KeyEvent.VK_SPACE);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_DOWN);
			robot.keyRelease(KeyEvent.VK_DOWN);
			robot.keyPress(KeyEvent.VK_DOWN);
			robot.keyRelease(KeyEvent.VK_DOWN);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(5000);

			
			
			robot.keyPress(KeyEvent.VK_TAB);
			robot.keyRelease(KeyEvent.VK_TAB);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_SPACE);
			robot.keyRelease(KeyEvent.VK_SPACE);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_DOWN);
			robot.keyRelease(KeyEvent.VK_DOWN);
			robot.keyPress(KeyEvent.VK_DOWN);
			robot.keyRelease(KeyEvent.VK_DOWN);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(5000);
			Step2Next.click();
			Thread.sleep(5000);
			//--------------to be removed later
			Step2Next.click();
			Thread.sleep(5000);
			Step2Next.click();
			Thread.sleep(5000);
			Step2Next.click();
			Thread.sleep(5000);
			
			
			
			WebElement findtext = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//p[contains(., '100') and contains(., '% Completed')])[2]")));
			if(findtext.isDisplayed()) {
				
				sendStatusToGoogleChat("Director 2 Details Completed");
				
			}
			
		
			
			
    		
	}
        
        public void Directordetails2_Getvalues(WebDriver driver) throws InterruptedException, AWTException {
        	
        	Dir2edit.click();
       	    Thread.sleep(5000);
       	    WebElement inputField6 = driver.findElement(By.name("name")); 
            Director2_name = inputField6.getAttribute("value"); 
            System.out.println("Input value: " + Director2_name);
            Thread.sleep(5000);
            
            Director2_Nationality = driver.findElement(By.xpath("(//input[@role='combobox'])[2]//preceding-sibling::div[text()]")).getText();
            Thread.sleep(5000);
            
            WebElement inputField7 = driver.findElement(By.name("email")); 
            Director2_email = inputField7.getAttribute("value"); 
            System.out.println("Input value: " + Director2_email); 
            Thread.sleep(5000);
            
            WebElement inputField8 = driver.findElement(By.name("mobile")); 
            Director2_mobileno = inputField8.getAttribute("value"); 
            System.out.println("Input value: " + Director2_mobileno);
            Thread.sleep(5000);
            
            Director2_Role = driver.findElement(By.xpath("(//input[@role='combobox'])[2]//preceding-sibling::div[text()]")).getText();
            Thread.sleep(5000);
            
            Submit.click();
    		Thread.sleep(5000);
    		
    		Complete_step2.click();
    		Thread.sleep(5000);
    		
    		clickhere.click();
    		Thread.sleep(5000);
    		
    		Director2_Aadhaarfront = driver.findElement(By.xpath("(//div[@class='p-4 space-y-4'])[1]/div/div/p[text()]")).getText();
    		Thread.sleep(5000);
    		Director2_Aadhaarback = driver.findElement(By.xpath("(//div[@class='p-4 space-y-4'])[2]/div/div/p[text()]")).getText();
    		Thread.sleep(5000);
    		Director2_PassportsizePh = driver.findElement(By.xpath("(//div[@class='p-4 space-y-4'])[3]/div/div/p[text()]")).getText();
    		Thread.sleep(5000);
    		Director2_PAN = driver.findElement(By.xpath("(//div[@class='p-4 space-y-4'])[4]/div/div/p[text()]")).getText();
    		Thread.sleep(5000);
    		Director2_Sign1 = driver.findElement(By.xpath("(//div[@class='p-4 space-y-4'])[5]/div/div/p[text()]")).getText();
    		Thread.sleep(5000);
    		Director2_Sign2 = driver.findElement(By.xpath("(//div[@class='p-4 space-y-4'])[6]/div/div/p[text()]")).getText();
    		Thread.sleep(5000);
    		Director2_Sign3 = driver.findElement(By.xpath("(//div[@class='p-4 space-y-4'])[7]/div/div/p[text()]")).getText();
    		Thread.sleep(5000);
    		Director2_Bankst = driver.findElement(By.xpath("(//div[@class='p-4 space-y-4'])[8]/div/div/p[text()]")).getText();
    		Thread.sleep(5000);
            
    		Step2Next.click();
			Thread.sleep(5000);
			
			Director2_EduQualification = driver.findElement(By.xpath("(//div[@class='css-b8d1o4'])[1]/div[text()]")).getText();
			Thread.sleep(5000);
			Director2_Placeofbirth = driver.findElement(By.xpath("(//div[@class='css-b8d1o4'])[2]/div[text()]")).getText();
			Thread.sleep(5000);
			Director2_Occupation = driver.findElement(By.xpath("(//div[@class='css-b8d1o4'])[3]/div[text()]")).getText();
			Thread.sleep(5000);
			
			Step2Next.click();
			Thread.sleep(5000);
			
			 WebElement inputField9 = driver.findElement(By.name("director_addressLine1")); 
            Director2_addr1 = inputField9.getAttribute("value"); 
            System.out.println("Input value: " + Director2_addr1);
            Thread.sleep(5000);
            
            WebElement inputField10 = driver.findElement(By.name("director_addressLine2")); 
            Director2_addr2 = inputField10.getAttribute("value"); 
            System.out.println("Input value: " + Director2_addr2);
            Thread.sleep(5000);
            
            WebElement inputField11 = driver.findElement(By.name("director_pincode")); 
            Director2_pincode = inputField11.getAttribute("value"); 
            System.out.println("Input value: " + Director2_pincode);
            Thread.sleep(5000);
            
            WebElement inputField12 = driver.findElement(By.name("director_district")); 
            Director2_district = inputField12.getAttribute("value"); 
            System.out.println("Input value: " + Director2_district);
            Thread.sleep(5000);
            
            WebElement inputField13 = driver.findElement(By.name("director_state")); 
            Director2_state = inputField13.getAttribute("value"); 
            System.out.println("Input value: " + Director2_state);
            Thread.sleep(5000);
            
            WebElement inputField14 = driver.findElement(By.name("director_country")); 
            Director2_country = inputField14.getAttribute("value"); 
            System.out.println("Input value: " + Director2_country);
            Thread.sleep(5000);
            
            
            Director2_DurationYr =  driver.findElement(By.xpath("(//div[@class='css-b8d1o4'])[1]/div[text()]")).getText();
            Thread.sleep(5000);
            Director2_DurationMth = driver.findElement(By.xpath("(//div[@class='css-b8d1o4'])[2]/div[text()]")).getText();
            Thread.sleep(5000);
            
            Step2Next.click();
			Thread.sleep(5000);
        	
        	
       	
        	
        	

        	
        }
        
        
        
        
        public void Companydetails(WebDriver driver) throws InterruptedException, AWTException {
        	Robot robot = new Robot();
        	
        	clickElementByJS(driver, "(//div[@class='grow'][3]//child::p)[2]");
        	Thread.sleep(5000);
        	FindAndAddElementByJS(driver, "//input[@placeholder='Enter Email ID']", "Companytest@yopmail.com");
        	Thread.sleep(5000);
        	FindAndAddElementByJS(driver, "//input[@placeholder='Enter Mobile Number']", "9595959595");
        	Thread.sleep(5000);
        	companydetailsubmit.click();
        	Thread.sleep(5000);
        	
        	
        	clickElementByJS(driver, "(//p[text()='Own Property'])[2]//parent::div/parent::section");
        	Thread.sleep(5000);
        	Businesssubmit.click();
        	Thread.sleep(5000);
        	Businessconfirm.click();
        	Thread.sleep(5000);
        	
        	
        	FindAndAddElementByJS(driver, "//input[@placeholder='Enter Address Line 1']", "14th Street, Micheal nagar");
			Thread.sleep(3000);
			FindAndAddElementByJS(driver, "//input[@placeholder='Enter Address Line 2']", "Teynampet");
			Thread.sleep(3000);
			FindAndAddElementByJS(driver, "//input[@placeholder='Enter pin code']", "600018");
			Thread.sleep(8000);
			robot.keyPress(KeyEvent.VK_TAB);
			robot.keyRelease(KeyEvent.VK_TAB);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_SPACE);
			robot.keyRelease(KeyEvent.VK_SPACE);
			Thread.sleep(3000);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(5000);
			
			
			Step2Next.click();
			Thread.sleep(5000);
			
        	
        	
        }
        
        public void Companydetails_Getdvalues(WebDriver driver) throws InterruptedException, AWTException {
        	Robot robot = new Robot();
        	
        	clickElementByJS(driver, "//p[text()='Edit']");
        	Thread.sleep(5000);
        	clickElementByJS(driver, "//p[text()='Back']");
        	Thread.sleep(5000);
        	
        	 WebElement inputField6 = driver.findElement(By.name("office_email")); 
             Company_email = inputField6.getAttribute("value"); 
             System.out.println("Input value: " + Company_email);
             Thread.sleep(5000);
             
             WebElement inputField7 = driver.findElement(By.name("mobile")); 
             Company_mobile = inputField7.getAttribute("value"); 
             System.out.println("Input value: " + Company_mobile);
             Thread.sleep(5000);
             
             WebElement inputField8 = driver.findElement(By.name("capital_investment")); 
             Authorized_capital = inputField8.getAttribute("value"); 
             System.out.println("Input value: " + Authorized_capital);
             Thread.sleep(5000);
             
             WebElement inputField9 = driver.findElement(By.name("paid_up_capital")); 
             Paid_up_capital = inputField9.getAttribute("value"); 
             System.out.println("Input value: " + Paid_up_capital);
             Thread.sleep(5000);
             
             WebElement inputField10 = driver.findElement(By.name("face_value_share")); 
             Face_value_share = inputField10.getAttribute("value"); 
             System.out.println("Input value: " + Face_value_share);
             Thread.sleep(5000);
        	
             WebElement inputField11 = driver.findElement(By.name("no_of_shares")); 
             No_of_shares = inputField11.getAttribute("value"); 
             System.out.println("Input value: " + No_of_shares);
             Thread.sleep(5000);
             
             companydetailsubmit.click();
             Thread.sleep(5000);
             
             WebElement inputField12 = driver.findElement(By.name("addressLine1")); 
             Company_addr1 = inputField12.getAttribute("value"); 
             System.out.println("Input value: " + Company_addr1);
             Thread.sleep(5000);
             
             WebElement inputField13 = driver.findElement(By.name("addressLine2")); 
             Company_addr2 = inputField13.getAttribute("value"); 
             System.out.println("Input value: " + Company_addr2);
             Thread.sleep(5000);
             
             WebElement inputField14 = driver.findElement(By.name("pincode")); 
             Company_pincode = inputField14.getAttribute("value"); 
             System.out.println("Input value: " + Company_pincode);
             Thread.sleep(5000);
             
        	
             Company_locality = driver.findElement(By.xpath("//div[@class='css-b8d1o4']/div[text()]")).getText();
             Thread.sleep(5000);
             
             WebElement inputField15 = driver.findElement(By.name("city")); 
             Company_city = inputField15.getAttribute("value"); 
             System.out.println("Input value: " + Company_city);
             Thread.sleep(5000);
             
             WebElement inputField16 = driver.findElement(By.name("state")); 
             Company_state = inputField16.getAttribute("value"); 
             System.out.println("Input value: " + Company_state);
             Thread.sleep(5000);
             
             WebElement inputField17 = driver.findElement(By.name("district")); 
             Company_district = inputField17.getAttribute("value"); 
             System.out.println("Input value: " + Company_district);
             Thread.sleep(5000);
             
             WebElement inputField18 = driver.findElement(By.name("country")); 
             Company_country = inputField18.getAttribute("value"); 
             System.out.println("Input value: " + Company_country);
             Thread.sleep(5000);
             
             Step2Next.click();
             Thread.sleep(5000);
             
        	
        	 clickElementByJS(driver, "//p[text()='Confirm']");
        	 Thread.sleep(5000);
        	
        	
        	
        	Helpdeskdetail helpdesk = new Helpdeskdetail ();
 			helpdesk.PVT_AgentDashbaord(driver, Company_name1, Significance1, Company_name2, Significance2, Business_industry,
 					//Dir-1
 					Director1_name, Director1_Nationality, Director1_email, Director1_mobileno, Director1_Role, Director1_Aadhaarfront, Director1_Aadhaarback, 
 					Director1_PassportsizePh, Director1_PAN, Director1_Sign1, Director1_Sign2, Director1_Sign3, Director1_Bankst, Director1_EduQualification,
 					Director1_Placeofbirth, Director1_Occupation, Director1_addr1,Director1_addr2, Director1_pincode, Director1_district, Director1_state, 
 					Director1_country, Director1_DurationYr, Director1_DurationMth,
 			        //Dir-1
 			        Director2_name, Director2_Nationality, Director2_email, Director2_mobileno, Director2_Role, Director2_Aadhaarfront, Director2_Aadhaarback, 
 			        Director2_PassportsizePh, Director2_PAN, Director2_Sign1, Director2_Sign2, Director2_Sign3, Director2_Bankst, Director2_EduQualification,
 			        Director2_Placeofbirth, Director2_Occupation, Director2_addr1, Director2_addr2, Director2_pincode, Director2_district, Director2_state, 
 			        Director2_country, Director2_DurationYr, Director2_DurationMth,
 			        //Companydetails
 			        Company_email, Company_mobile, Authorized_capital, Paid_up_capital, Face_value_share, No_of_shares, Company_addr1, Company_addr2, Company_pincode,Company_locality,
 			       Company_city, Company_state, Company_district, Company_country
 			        
 					);
        }
        	    
        
      
		public static void sendStatusToGoogleChat(String message) {
			String k = "https://chat.googleapis.com/v1/spaces/AAAAaetqmbg/messages";
			RestAssured.baseURI = k;
			RequestSpecification httpRequest = RestAssured.given();
			JsonObject requestParams = new JsonObject();
			requestParams.addProperty("text", message);
			httpRequest.queryParam("key", "AIzaSyDdI0hCZtE6vySjMm-WEfRq3CPzqKqqsHI");
			httpRequest.queryParam("token", "lhk_rAymu2i3g_xYf_maZGR9f2iA2I_uqIrG8IrwXx4");
			httpRequest.header("Content-Type", "application/json");
			httpRequest.body(requestParams.toString());
			Response response = httpRequest.request(Method.POST);
			System.out.println(response.asPrettyString());
			
        }
		
		public static boolean isElementPresent(final WebDriver driver, By by) {
	        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	        try {
	            driver.findElement(by);
	            return true;
	        } catch (Exception e) {
	            return false;
	        } finally {
	            driver.manage().timeouts().implicitlyWait(0, TimeUnit.SECONDS);
	        }
	    }
		
		 public static void clickElementByJS(final WebDriver driver, String elementPath) {
		        JavascriptExecutor js = (JavascriptExecutor) driver;
		        WebElement targetElement = driver.findElement(By.xpath(elementPath));
		        js.executeScript("arguments[0].scrollIntoView(true);", targetElement);
		        js.executeScript("arguments[0].click();", targetElement);
		    }
		 
		    public static void FindAndAddElementByJS(final WebDriver driver, String elementPath,String input) {
		        JavascriptExecutor js = (JavascriptExecutor) driver;
		        WebElement targetElement = driver.findElement(By.xpath(elementPath));
		        js.executeScript("arguments[0].scrollIntoView(true);", targetElement);
		        targetElement.sendKeys(input);
		    }   
		    
        
}
