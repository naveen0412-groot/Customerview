package Helpdesk_flows;

import java.awt.AWTException;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import io.github.bonigarcia.wdm.WebDriverManager;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Helpdesk extends Helpdeskdetail {
	public Map<String, String> dataMap = new HashMap<String, String>();
	public WebDriver driver;

	String[][] data = null;

	@DataProvider(name = "itemsdata")
	public String[][] loginDataProvider() throws IOException, BiffException {
		data = readExcel();

		return data;

	}

	public String[][] readExcel() throws IOException, BiffException {
		FileInputStream excel = new FileInputStream(
				"\\\\14.140.167.188\\Vakilsearch\\VakilsearchSmokeTesting\\Excel\\HelpdeskCRM.xls");
		Workbook workbook = Workbook.getWorkbook(excel);
		Sheet sheet1 = workbook.getSheet("Selfserve");
		int rowCount = sheet1.getRows();
		int colCount = sheet1.getColumns();
		String testData[][] = new String[rowCount][colCount];
		for (int i = 0; i < rowCount; i++) {

			for (int j = 0; j < colCount; j++) {
				testData[i][j] = sheet1.getCell(j, i).getContents();
			}
		}

		System.out.println(testData.toString());
		return testData;

	}

	@BeforeClass

	public void initiateDriver() throws InterruptedException, AWTException {
		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
	}

	@Test(dataProvider = "itemsdata", priority = 1)

	public void Helpdeskflow(String url, String Email, String password, String Cmail, String Edit_Pstatus,
			String PVTService, String OPCService, String TMService, String GSTService, String Requester)
			throws InterruptedException, AWTException {

		dataMap.put("UrL", url);
		dataMap.put("Email", Email);
		dataMap.put("password", password);
		dataMap.put("Cmail", Cmail);
		dataMap.put("edit_Pstatus", Edit_Pstatus);
		dataMap.put("PVTService", PVTService);
		dataMap.put("OPCService", OPCService);
		dataMap.put("TMService", TMService);
		dataMap.put("GSTService", GSTService);
		dataMap.put("Requester", Requester);

		PageFactory.initElements(driver, Elements.class);

		   Helpdeskdetail helpdesk = new Helpdeskdetail ();
		   helpdesk.Login(driver, dataMap);
		   helpdesk.New_Ticket_Creation(driver,dataMap);
		   helpdesk.Payment_status(driver, dataMap);
		   helpdesk.Agent_dashboard(driver);	
		   helpdesk.GRC_navigation(driver);
		// helpdesk.PVTCross_sale(driver, dataMap);
		// helpdesk.OPCCross_sale(driver, dataMap);
		// helpdesk.TMCross_sale(driver, dataMap);		 
		// helpdesk.PVTTicket_closure(driver, dataMap);
		// helpdesk.OPCTicket_closure(driver, dataMap);
		// helpdesk.TMTicket_closure(driver, dataMap);
		// helpdesk.GSTTicket_closure(driver, dataMap);
//		 helpdesk.New_CRM_Handovernotes(driver);
		
		

		Customerview pvt = new Customerview();
//		pvt.companyname(driver);
//		System.out.println("Company name has been submitted successfully");
		pvt.Directordetails1(driver);
		pvt.Directordetails2(driver);

	}


	@Test(dataProvider = "itemsdata", priority = 2)
	public void testRunGST(String url, String Email, String password, String Cmail, String Edit_Pstatus,
			String PVTService, String OPCService, String TMService, String GSTService, String Requester) throws InterruptedException, AWTException {
		dataMap.put("GSTService", GSTService);
		PageFactory.initElements(driver, this);
		Helpdeskdetail helpdesk = new Helpdeskdetail();
		helpdesk.GSTCross_sale(driver, dataMap);
		helpdesk.Payment_status(driver, dataMap);
		helpdesk.assigned_To(driver);
		testGST GST = new testGST();
		GST.createGST(driver);
		GST.basicInformation(driver);
		GST.personalFlow(driver);
		GST.businessFlow(driver);
		//OnepageCRM flow
		testOnePageCRM onePage = new testOnePageCRM();
		onePage.getOnePageURL(driver);
		onePage.onePageLogin(driver);
		onePage.ticketsearch(driver);
		

	}

	@AfterTest
	public void CloseBrowser() throws InterruptedException {
		Thread.sleep(4000);
		driver.close();
	}

	


}
