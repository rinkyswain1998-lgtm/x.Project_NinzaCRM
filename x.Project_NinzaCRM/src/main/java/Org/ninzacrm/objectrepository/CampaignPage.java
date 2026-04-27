package Org.ninzacrm.objectrepository;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class CampaignPage {
		
		//declaration
		@FindBy(xpath="//select[class='form-control']")
		private WebElement DropdownLink ;
		
		@FindBy(xpath="//input[@type='text']")
		private WebElement SearchTextFeild ;
		
		@FindBy(xpath="//span[text()='Create Campaign']")
		private static WebElement CreateCampaignButton;
		
		//initialization
				public CampaignPage(WebDriver driver) {
					PageFactory.initElements(driver, this);
				}

				public WebElement getDropdownLink() {
					return DropdownLink;
				}

				public WebElement getSearchTextFeild() {
					return SearchTextFeild;
				}

				public static WebElement getCreateCampaignButton() {
					return CreateCampaignButton;
				}

	}



