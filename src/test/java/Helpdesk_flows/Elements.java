package Helpdesk_flows;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Elements {
	
	@FindBy (xpath = "//input[@class='form-control floating-input email']")
	public static WebElement Username;
	
	@FindBy (xpath = "/html[1]/body[1]/section[1]/div[1]/div[2]/div[3]/div[1]/input[1]")
	public static WebElement Password;
	
	@FindBy (xpath = "/html[1]/body[1]/section[1]/div[1]/div[2]/button[1]")
	public static WebElement Signin ;
	
	@FindBy (xpath = "(//a[contains(text(),'Helpdesk')])[1]")
	public static WebElement Helpdeskdropdown ;
	
	@FindBy (xpath = "(//a[contains(text(),'New Ticket')])[1]")
	public static WebElement Newticket ;
	
	@FindBy (xpath = "//span[@id='select2-requesters_select_new_ticket-container']")
	public static WebElement Ticketorsearch ;
	
	@FindBy (xpath = "//li[contains(text(),'auto_selfservice@yopmail.com - 9361959308 - QE Test Team')]")
	public static WebElement Ticketorselect ;
	
	@FindBy (xpath = "//span[@id='select2-ticket_new_city-container']//parent::span")
	public static WebElement Choosecity ;
	
	@FindBy (xpath = "//li[contains(text(),'Chennai')]")
	public static WebElement Cityselect ;
	
	@FindBy (xpath = "(//span[@class='select2-selection select2-selection--single'])[3]")
	public static WebElement Chooseservice ;
	
	@FindBy (xpath = "//li[contains(text(),'Private Limited Company Registration')]")
	public static WebElement Serviceselect ;
	
	@FindBy (xpath = "//iframe[contains(@title, 'Rich Text Editor, ticket_new_description')]")
	public static WebElement Description ;
	
	@FindBy (xpath = "//input[@value='Create Ticket']")
	public static WebElement CreateSubmit ;
	
	@FindBy(xpath="//span[@id='select2-assigned_to_handover-container']")
	public static WebElement AssignedTo;
	
	@FindBy (xpath = "//span[contains(text(),'Please select payment status')]")
	public static WebElement PaymentStatusClick ;
	
	@FindBy (xpath = "(//input[@class='select2-search__field'])[3]")
	public static WebElement Editsearch ;
	
	@FindBy (xpath = "(//input[@value='Update'])[1]")
	public static WebElement Edit_Update ;
	
	
	@FindBy (xpath = "//a[contains(text(),'Customer Dashboard')]")
	public static WebElement Customerdashabord ;
	
	@FindBy(xpath ="(//div[@class='styles_grcInputField__gkWzp   '])[1]/input")
	public static WebElement comp_names;
	
	@FindBy (xpath = "//a[@id='crossSaleNew']")
	public static WebElement Crosssale ;
	
	@FindBy (xpath = "(//input[@class='select2-search__field'])[1]")
	public static WebElement Cross_salesearch ;
	
	@FindBy (xpath = "//li[@class='select2-results__option select2-results__option--highlighted']")
	public static WebElement Cross_saleselect ;
	
	@FindBy (xpath = "(//li[contains(text(),'Trademark Registration')])[1]")
	public static WebElement TMCross_saleselect ;
	
	@FindBy (xpath = "//button[@class='btn btn-default btn-u cross_sale_ticket_create']")
	public static WebElement Cross_salecreate ;
	
	
	@FindBy (xpath = "//a[@class='btn recent_tickets']")
	public static WebElement Recenttickets ;
	
	
	@FindBy (xpath = "//input[@placeholder='ticket id']")
	public static WebElement Searchticketid ;
	
	@FindBy (xpath = "//input[@value='Search']")
	public static WebElement Searchsubmit ;
	
	@FindBy (xpath = "(//a[@class='ticket_index_tooltip ticket_link_title'])[1]")
	public static WebElement Ticketclick ;
	
	@FindBy (xpath = "//span[contains(text(),'Search for a requester')]")
	public static WebElement Requester  ;
	
	@FindBy (xpath = "(//input[@class='select2-search__field'])[6]")
	public static WebElement Requestersearch ;
	
	@FindBy (xpath = "//li[contains(text(),'aej@gmail.com [  ]')]")
	public static WebElement Requestervalue ;
	
	@FindBy (xpath = "//button[contains(text(),'No, Update this service')]")
	public static WebElement Noupdate ;
	
	
	@FindBy (xpath = "(//button[@class='btn-link'])[3]")
	public static WebElement Docuploadlink ;
	
	
	// PVT Self serve flow
	
	@FindBy(xpath ="(//div[@class='styles_grcInputField__gkWzp   '])[2]/input")
	public static WebElement Companyname_1 ;
	
	@FindBy(xpath =("(//textarea[@rows='2'])[1]"))
	public static WebElement Companyname1_significance ;
	
	
	@FindBy(xpath ="(//div[@class='styles_grcInputField__gkWzp   '])[3]/input")
	public static WebElement Companyname_2 ;
	
	@FindBy(xpath =("(//textarea[@rows='2'])[2]"))
	public static WebElement Companyname2_significance ;
		
	//@FindBy(xpath =("//button[@xpath='1']"))
	@FindBy(xpath =("(//button[@type='button'])[1]"))
	public static WebElement Comp_savebutton ;
	
	@FindBy(xpath ="//div[@class='styles_grcInputField__gkWzp  cursor-pointer ']")
	//@FindBy(xpath="//input[@name='business_objective']")
	public static WebElement comp_Business;
	
	@FindBy(xpath ="(//div[@class='grow'][2]//child::p)[2]")
	public static WebElement Director_details;
	
	@FindBy (xpath = "(//p[contains(text(),'Fill Step 1')])[1]")
	public static WebElement Director1_filldetails  ;
	
	@FindBy (xpath = "(//p[contains(text(),'Fill Step 1')])[2]")
	public static WebElement Director2_filldetails ;
	
	@FindBy (xpath = "//input[@placeholder='Enter name']")
	public static WebElement Director_name ;
	
	@FindBy (xpath = "//div[contains(text(),'Select nationality')]")
	public static WebElement Director_nationality ;
	
	@FindBy (xpath = "//input[@placeholder='Enter email']")
	public static WebElement Director_email ;	
	
	@FindBy (xpath = "//input[@placeholder='Enter mobile number']")
	public static WebElement Director_mobileno ;	
	
	
	@FindBy (xpath = "//div[contains(text(),'Select role')]")
	public static WebElement Director_role ;
	
	@FindBy (xpath = "//p[contains(text(),'Make this Director as an “★ Authorised signatory')]")
	public static WebElement Authorized_signatory ;
	
	@FindBy (xpath = "//p[contains(text(),'Done')]")
	public static WebElement Submit ;
	
	@FindBy (xpath = "//p[contains(text(),'Complete Step 2')]")
	public static WebElement Complete_step2 ;
	
	@FindBy (xpath = "(//div[@class='flex gap-4 '])[1]/button")
	public static WebElement Adhaarcard_front ;
	
	@FindBy (xpath = "(//div[@class='flex gap-4 '])[1]/button")
	public static WebElement Adhaarcard_back ;
	
	@FindBy (xpath = "(//div[@class='flex gap-4 '])[1]/button")
	public static WebElement Passportsize_photo ;
	
	@FindBy (xpath = "(//div[@class='flex gap-4 '])[1]/button")
	public static WebElement Pancard ;	
	
	@FindBy (xpath = "(//div[@class='flex gap-4 '])[1]/button")
	public static WebElement Bank_statement ;
	
	@FindBy (xpath = "(//div[@class='flex gap-4 '])[1]/button")
	public static WebElement Sign ;
	

	@FindBy (xpath = "//p[contains(text(),'Upload by myself')]")
	public static WebElement Uploadmyself  ;
	
	
	@FindBy (xpath = "//span[contains(text(),'click here')]")
	public static WebElement clickhere ;
	
	@FindBy (xpath = "(//img[@alt='icon'])[1]")
	public static WebElement Dir1edit ;
	
	@FindBy (xpath = "(//img[@alt='icon'])[2]")
	public static WebElement Dir2edit ;
	
	
	//PVT Agent dashboard 
	
	@FindBy (xpath = "//div[@class='select_secondary_activity_checkbox']/input[1]")
	public static WebElement SecondaryActivity ;
	
	@FindBy (xpath = "//label[text()='Spice code']")
	public static WebElement Spicecode ;
	
	
	@FindBy (xpath = "//button[contains(text(),'Confirm business industry')]")
	public static WebElement ConfirmBusiness ;
	
	@FindBy (xpath = "//span[@style='float: right;']/img")
	public static WebElement Companynamenext ;
	
	
	@FindBy (xpath = "//span[@style='float: left;']/img")
	public static WebElement Companynameprevious ;
	
	@FindBy (xpath = "(//i[@data-original-title='Click to Lock'])[1]")
	public static WebElement Cname1lock ;
	
	@FindBy (xpath = "(//i[@data-original-title='Click to Lock'])2]")
	public static WebElement Cname2lock ;
	
	
	@FindBy (xpath = "//button[contains(text(), 'Submit Names')]")
	public static WebElement Companysubmit ;
	
	
	@FindBy (xpath = "//div[text()='Director/Founder Details']")
	public static WebElement Director_FounderDetails ;
	
	@FindBy (xpath = "(//button[text()='Submit'])[1]")
	public static WebElement Contactsubmit ;
	
	@FindBy (xpath = "(//button[text()='Submit'])[2]")
	public static WebElement Placeofbirthsubmit ;
	
	@FindBy (xpath = "(//button[text()='Submit'])[3]")
	public static WebElement Educationconfirm ;
	
	@FindBy (xpath = "//input[@name='invoice_number']")
	public static WebElement Invoicenumber ;
	
	@FindBy (xpath = "(//button[text()='Submit'])[4]")
	public static WebElement Invoicenoconfirm ;
	
	@FindBy (xpath = "(//button[text()='Submit'])[5]")
	public static WebElement idconfirm ;
	
//	@FindBy (xpath = "")
//	public static WebElement  ;
	
//	@FindBy (xpath = "")
//	public static WebElement  ;
	
//	@FindBy (xpath = "")
//	public static WebElement  ;
	
//	@FindBy (xpath = "")
//	public static WebElement  ;
	
//	@FindBy (xpath = "")
//	public static WebElement  ;
	
//	@FindBy (xpath = "")
//	public static WebElement  ;
	
//	@FindBy (xpath = "")
//	public static WebElement  ;
	
//	@FindBy (xpath = "")
//	public static WebElement  ;
	
//	@FindBy (xpath = "")
//	public static WebElement  ;
	
//	@FindBy (xpath = "")
//	public static WebElement  ;
	
//	@FindBy (xpath = "")
//	public static WebElement  ;
	
//	@FindBy (xpath = "")
//	public static WebElement  ;
	
	
	
	@FindBy(xpath="//*[@id=\"__next\"]/div/div/div[2]/main/section/section/form/div[1]/div/div[2]/div/div[2]/div/div[3]/div[1]/div[1]")
	public static WebElement industry_selection;

	@FindBy (xpath = "//p[contains(text(),'Next')]")
	public static WebElement Step2Next ;
	
	@FindBy (xpath = "//div[contains(text(),'Enter educational qualification')]")
	public static WebElement EduQualification ;	

	
	@FindBy(xpath="//input[@id='option-Do you own any trademarks in the name of your company?-yes']")
	public static WebElement tm_doc;
	
	@FindBy(xpath="//button[@type='submit']")
	public static WebElement comp_submit;
	

	@FindBy (xpath = "(//p[contains(text(),'2')])[2]")
	public static WebElement director_selection ;
	
//	@FindBy (xpath = "//div[contains(text(),'Enter place of birth')]")
//	public static WebElement  ;	
			
	
	
	
	//GST flow
	
		@FindBy(xpath="//input[@type='select']")
		public static WebElement companyName;
			
		@FindBy(xpath="(//div[@class='flex gap-1 items-center'])[3]")
		public static WebElement selectBusinessActivity;
		
		@FindBy(xpath="//input[@type='text']")
		public static WebElement enterBusinessSells;
		
		@FindBy(xpath="//img[@alt='calender']")
		public static WebElement clickCalender;
		
		@FindBy(xpath="//button[@aria-label='1 January 2025']")
		public static WebElement selectDatePicker;
		
		@FindBy(xpath="//button[@type='submit']")
		public static WebElement clickSubmit;	
		
		@FindBy(xpath="//div[@class='p-[12px]']")
		public static WebElement quickImport;
		
		@FindBy(xpath="//p[text()='No, it’s for another company']")
		public static WebElement anotherCmpy;
		
		@FindBy(xpath="//p[text()='Next']")
		public static WebElement clickNext;
		
		@FindBy(xpath="(//p[text()='Upload'])[1]")
		public static WebElement clickUpload;
		
		@FindBy(xpath="//p[text()='Premises owned by you']")
		public static WebElement ownProperty;
		
		@FindBy(xpath="//p[text()='Submit']")
		public static WebElement clickPropertySubmit;
		
		@FindBy(xpath="//p[text()='Confirm']")
		public static WebElement clickConfirm;
		
		@FindBy(xpath="(//p[text()='Change'])[2]")
		public static WebElement changeOfficePropertyType;
		
		
		@FindBy(xpath="//p[text()='Premises owned by father, mother, sibling, or spouse']")
		public static WebElement familyProperty;
		
		@FindBy(xpath="//p[text()='Premises taken on rent/lease']")
		public static WebElement rentalProperty;
		
		@FindBy(xpath="//p[text()='Fully rental property']")
		public static WebElement fullyRentalProperty;

		@FindBy(xpath="//p[text()='Shared / virtual space']")
		public static WebElement sharedRentalProperty;
		
		@FindBy(xpath="(//p[text()='Upload'])[3]")
		public static WebElement sharedSpaceDocs;

		@FindBy(xpath="//div[@class=' grow hideScroll bg-[#fff]  overflow-auto ']")
		public static WebElement scrollUploadFrame;

		//OnePage CRM Flow
		
		@FindBy(xpath="//p[text()='Continue with Google']")
		public static WebElement clickGoogleLoginButton;

		@FindBy(xpath="//input[@type='email']")
		public static WebElement enterEmail;

		@FindBy(xpath="//span[text()='Next']")
		public static WebElement accountNext;

		@FindBy(xpath="//input[@type='password']")
		public static WebElement enterPassword;
				
		@FindBy(xpath="//span[text()='Continue']")
		public static WebElement accountContinue;

		@FindBy(xpath="//button[text()='Click to Start Working']")
		public static WebElement buttonFreezePopup;
		
		@FindBy(xpath="//img[@alt='Search']")
		public static WebElement clickSearchIcon;
		
		@FindBy(xpath="//input[(@class='m_8fb7ebe7 mantine-Input-input')and(@type='text')]")
		public static WebElement enterTicketSearch;
		
		@FindBy(xpath="//div[(text()='XXXXX7221')and(@class='ticketNo')]")
		public static WebElement clickTicketID;
		
		//  NewCRM 
		
		@FindBy (xpath = "//input[@placeholder='Enter email']")
		public static WebElement NCRMUsername;
		
		@FindBy (xpath = "//input[@placeholder='Password']")
		public static WebElement NCRMPassword;
		
		@FindBy (xpath = "//button[@type='submit']")
		public static WebElement NCRMSignin;
		
		@FindBy (xpath = "//span[contains(text(),'J/I')]")
		public static WebElement  JustinBK;
		
		@FindBy (xpath = "//input[@id='search']")
		public static WebElement Ticketsearch ;
		
		@FindBy (xpath = "//i[@class='fas fa-fw vs-more fz-24']")
		public static WebElement Bluemenu ;
		
		@FindBy (xpath = "//button[contains(text(),'Transfer Ticket')]")
		public static WebElement Transferticket ;
		
		@FindBy (xpath = "(//button[contains(text(),'Transfer Ticket')])[2]")
		public static WebElement Transfersubmit  ;
		
		@FindBy (xpath = "//button[@type='submit']")
		public static WebElement companydetailsubmit  ;
		
		@FindBy (xpath = "//button[text()='Submit']")
		public static WebElement Businesssubmit  ;
		
		@FindBy (xpath = "//button[text()='Confirm']")
		public static WebElement Businessconfirm ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;	
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;	
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;	
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;	
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;	
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;	
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;	
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;	
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;	
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;	
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;	
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;	
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;	
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;	
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
//		@FindBy (xpath = "")
//		public static WebElement  ;
		
		
		
}
