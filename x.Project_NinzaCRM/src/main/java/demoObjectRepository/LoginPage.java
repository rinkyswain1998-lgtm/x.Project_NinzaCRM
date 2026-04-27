package demoObjectRepository;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class LoginPage {

		//public static void main(String[] args) {
			// TODO Auto-generated method stub

		
		//WebDriver driver =new ChromeDriver();
		//driver.findElement();
		
		//declaration
		@FindBy(xpath="//input[@id='Email']")
		private WebElement EmailTextField;
		
		@FindBy(xpath="//input[@id='Password']")
		private WebElement PasswordTextField;
		
		@FindBy(xpath="//input[@value='Log in']")
		private WebElement LoginButton;
		
		//initialization
		public LoginPage(WebDriver driver) {
			PageFactory.initElements( driver,this);
		}
		//getters
		public WebElement getEmailTextField() {
			return EmailTextField;
		}

		public WebElement getPasswordTextField() {
			return PasswordTextField;
		}

		public WebElement getLoginButton() {
			return LoginButton;
		}
		
		
		}





