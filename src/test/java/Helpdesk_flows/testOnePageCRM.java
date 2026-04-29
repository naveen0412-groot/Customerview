package Helpdesk_flows;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class testOnePageCRM extends Elements {
	Properties prop = new Properties();
	
	public void getOnePageURL(WebDriver driver) {
		try (FileInputStream inputData = new FileInputStream(
				"C:\\Users\\vakilsearch\\Documents\\GitHub\\vs-qa-automation\\selfserve\\src\\test\\java\\Helpdesk_flows\\testInput")) {
			prop.load(inputData);
			String onePageURL = prop.getProperty("OnePageURL");
			driver.get(onePageURL);
			Thread.sleep(3000);
		}
		catch(Exception e) {
			System.out.println("Error in GetURL" + e);
		}	
	}
	
	public void onePageLogin(WebDriver driver) throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, 10);
		WebElement LoginButton = wait.until(ExpectedConditions.elementToBeClickable(clickGoogleLoginButton));
		LoginButton.click();
		Thread.sleep(1000);
		WebElement emailID = wait.until(ExpectedConditions.elementToBeClickable(enterEmail));
		emailID.sendKeys(prop.getProperty("Email"));
		accountNext.click();
		WebElement Password = wait.until(ExpectedConditions.elementToBeClickable(enterPassword));
		Password.sendKeys(prop.getProperty("Password"));
		accountNext.click();
		WebElement Continue = wait.until(ExpectedConditions.elementToBeClickable(accountContinue));
		Continue.click();
		try {
		Thread.sleep(3000);	
		if(buttonFreezePopup.isDisplayed()==true) {
			buttonFreezePopup.click();
		}
		}
		catch(Exception e) {
			System.out.println("Freeze popup is not shown");
		}
		
	}
	public void ticketsearch(WebDriver driver) throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, 10);
		WebElement searchIcon = wait.until(ExpectedConditions.elementToBeClickable(clickSearchIcon));
		searchIcon.click();
		WebElement TicketSearch = wait.until(ExpectedConditions.elementToBeClickable(enterTicketSearch));
		TicketSearch.sendKeys(prop.getProperty("SearchTicketID"));
		try {
			Robot robot = new Robot();
			robot.delay(2000);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		Thread.sleep(3000);
		clickTicketID.click();
	}
	
}
