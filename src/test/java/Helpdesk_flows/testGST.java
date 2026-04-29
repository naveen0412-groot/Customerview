package Helpdesk_flows;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class testGST extends Elements {
	Properties prop = new Properties();

	public void createGST(WebDriver driver) {

		try (FileInputStream inputData = new FileInputStream(
				"C:\\Users\\vakilsearch\\Documents\\GitHub\\vs-qa-automation\\selfserve\\src\\test\\java\\Helpdesk_flows\\testInput")) {
			prop.load(inputData);

			String grcURL = prop.getProperty("GSTURL");
			driver.get(grcURL);
			Thread.sleep(3000);
			if (quickImport.isDisplayed() == true) {
				anotherCmpy.click();
				Thread.sleep(3000);
				System.out.println("No, it's an another company. Don't import the data");
			} else {
				System.out.println("Quick import popup doesn't exists");
			}
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public void basicInformation(WebDriver driver) {
		try (FileInputStream inputData = new FileInputStream(
				"C:\\Users\\vakilsearch\\Documents\\GitHub\\vs-qa-automation\\selfserve\\src\\test\\java\\Helpdesk_flows\\testInput")) {
			prop.load(inputData);
			WebDriverWait wait = new WebDriverWait(driver, 10);
			WebElement shopName = wait.until(ExpectedConditions.elementToBeClickable(companyName));
			shopName.sendKeys(prop.getProperty("CompanyShopName"));
			WebElement BusinessActivity = wait.until(ExpectedConditions.elementToBeClickable(selectBusinessActivity));
			BusinessActivity.click();
			WebElement BusinessSells = wait.until(ExpectedConditions.elementToBeClickable(enterBusinessSells));
			BusinessSells.sendKeys(prop.getProperty("Product"));
			WebElement CalenderIcon = wait.until(ExpectedConditions.elementToBeClickable(clickCalender));
			CalenderIcon.click();
			WebElement DatePicker = wait.until(ExpectedConditions.elementToBeClickable(selectDatePicker));
			DatePicker.click();
			WebElement Submit = wait.until(ExpectedConditions.elementToBeClickable(clickSubmit));
			Submit.click();
			WebElement basicNext = wait.until(ExpectedConditions.elementToBeClickable(clickNext));
			basicNext.click();
			System.out.println("Basic information updated successfully");
		} catch (Exception e) {
			System.out.println("Self-serve flow: " + e);
		}
	}

	public void personalFlow(WebDriver driver) throws InterruptedException {
		// Upload Pancard
		WebDriverWait wait = new WebDriverWait(driver, 10);
		WebElement clickUploadButton = wait.until(ExpectedConditions.elementToBeClickable(clickUpload));
		clickUploadButton.click();
		Thread.sleep(3000);

		String filePath1 = "C:\\Users\\vakilsearch\\Downloads\\Syed PAN.jpg";
		docsupload(filePath1);
		System.out.println("Document: PAN Uploaded");
		Thread.sleep(3000);

		// Upload Aadhar Front
		clickUpload.click();
		String filePath2 = "C:\\Users\\vakilsearch\\Downloads\\Syed - Aadhar Front.jpg";
		docsupload(filePath2);
		System.out.println("Document: Aadhar Front Uploaded");
		Thread.sleep(3000);

		// Upload Aadhar Back
		clickUpload.click();
		String filePath3 = "C:\\Users\\vakilsearch\\Downloads\\Syed - Aadhar Back.jpg";
		docsupload(filePath3);
		System.out.println("Document: Aadhar Back Uploaded");
		Thread.sleep(3000);

		// Upload Passport size photo
		clickUpload.click();
		String filePath4 = "C:\\Users\\vakilsearch\\Downloads\\Syed PAN.jpg";
		docsupload(filePath4);
		System.out.println("Document: Passport size photo Uploaded");
		Thread.sleep(3000);

		WebElement personalDocsNext = wait.until(ExpectedConditions.elementToBeClickable(clickNext));
		personalDocsNext.click();
		System.out.println("Personal information updated successfully");
	}

	public void businessFlow(WebDriver driver) throws InterruptedException {
		Thread.sleep(2000);
		WebDriverWait wait = new WebDriverWait(driver, 30);
		String filePath1 = "C:\\Users\\vakilsearch\\Downloads\\Syed PAN.jpg";
		try {
			if (ownProperty.isDisplayed() == true) {
				ownProperty.click();
				clickPropertySubmit.click();
				Thread.sleep(3000);
				if (clickConfirm.isDisplayed() == true) {

					WebElement clickConfirmSelection = wait
							.until(ExpectedConditions.elementToBeClickable(clickConfirm));
					clickConfirmSelection.click();
				}
			}
		} catch (Exception e) {
			System.out.println("Business propert selection not required" + e);
		}

		Thread.sleep(2000);

		// Electricity bill
		WebElement clickUploadButton = wait.until(ExpectedConditions.elementToBeClickable(clickUpload));
		clickUploadButton.click();
		Thread.sleep(3000);

		docsupload(filePath1);
		System.out.println("Document: Electricity bill Uploaded");
		Thread.sleep(2000);
		System.out.println("Own property documents uploaded successfully");

		// Change Office property type - Family property
		WebElement updateFamilyPropertyType = wait
				.until(ExpectedConditions.elementToBeClickable(changeOfficePropertyType));
		updateFamilyPropertyType.click();
		WebElement selectFamilyPropertyType = wait.until(ExpectedConditions.elementToBeClickable(familyProperty));
		selectFamilyPropertyType.click();
		clickPropertySubmit.click();

		// Upload consent letter
		Thread.sleep(3000);
		driver.navigate().refresh();
		WebElement uploadConsentLetter = wait.until(ExpectedConditions.elementToBeClickable(clickUpload));
		uploadConsentLetter.click();
		Thread.sleep(2000);
		docsupload(filePath1);
		System.out.println("Document: Consent letter uploaded");
		Thread.sleep(2000);
		driver.navigate().refresh();
		Thread.sleep(2000);

		// Upload Relational proof
		WebElement uploadRelationalProof = wait.until(ExpectedConditions.elementToBeClickable(clickUpload));
		uploadRelationalProof.click();
		Thread.sleep(3000);
		docsupload(filePath1);
		System.out.println("Document: Relational proof uploaded");
		Thread.sleep(3000);
		System.out.println("Family property documents uploaded successfully");

		// Change Office property type - Fully Rental property
		WebElement updateFullyRentPropertyType = wait
				.until(ExpectedConditions.elementToBeClickable(changeOfficePropertyType));
		updateFullyRentPropertyType.click();
		WebElement selectRentalPropertyType = wait.until(ExpectedConditions.elementToBeClickable(rentalProperty));
		selectRentalPropertyType.click();
		fullyRentalProperty.click();
		clickPropertySubmit.click();

		// Upload NOC
		WebElement NOC = wait.until(ExpectedConditions.elementToBeClickable(clickUpload));
		NOC.click();
		Thread.sleep(2000);
		docsupload(filePath1);
		System.out.println("Document: NOC uploaded");
		Thread.sleep(3000);
		driver.navigate().refresh();
		Thread.sleep(2000);

		// Upload Commercial rental agreement
		WebElement Commercialrentalagreement = wait.until(ExpectedConditions.elementToBeClickable(clickUpload));
		Commercialrentalagreement.click();
		Thread.sleep(2000);
		docsupload(filePath1);
		System.out.println("Document: Commercial rental agreement uploaded");
		Thread.sleep(2000);
		System.out.println("Fully Rental property documents uploaded successfully");

		// Change Office property type - Shared/Virtual Rental property
		WebElement updateSharedRentPropertyType = wait
				.until(ExpectedConditions.elementToBeClickable(changeOfficePropertyType));
		updateSharedRentPropertyType.click();
		WebElement selectSharedSpacePropertyType = wait.until(ExpectedConditions.elementToBeClickable(rentalProperty));
		selectSharedSpacePropertyType.click();
		sharedRentalProperty.click();
		clickPropertySubmit.click();

		// Upload Rental Agreement
		WebElement rentalagreement = wait.until(ExpectedConditions.elementToBeClickable(clickUpload));
		rentalagreement.click();
		Thread.sleep(2000);
		docsupload(filePath1);
		System.out.println("Document: Rental agreement uploaded");
		Thread.sleep(2000);
		driver.navigate().refresh();
		Thread.sleep(2000);

		// Upload Membership Agreement
		JavascriptExecutor scroll = (JavascriptExecutor) driver;
		scroll.executeScript("arguments[0].scrollIntoView(true);", sharedSpaceDocs);
		WebElement membershipAgreement = wait.until(ExpectedConditions.elementToBeClickable(sharedSpaceDocs));
		membershipAgreement.click();
		Thread.sleep(2000);
		docsupload(filePath1);
		System.out.println("Document: Membership agreement uploaded");
		Thread.sleep(2000);
		System.out.println("Shared/Virtual Rental property documents uploaded successfully");
		WebElement businessDocsNext = wait.until(ExpectedConditions.elementToBeClickable(clickNext));
		businessDocsNext.click();
		System.out.println("GST self-serve flow updated successfully");
	}

	public void docsupload(String filePath) {
		StringSelection stringSelection = new StringSelection(filePath);
		Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
		clipboard.setContents(stringSelection, null);

		// Paste the file path from the clip board
		try {
			Robot robot = new Robot();
			robot.delay(2000); // Delay to allow the file dialog to open

			// Press Ctrl+V to paste the file path
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);

			// Press Enter to confirm the file selection
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
