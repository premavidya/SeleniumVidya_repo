package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
@FindBy(id="Email")
private WebElement emailTextField;

@FindBy(id="Password")
private WebElement passwordTextField;

@FindBy(id="RememberMe")
private WebElement rememberMeCheckBox;

@FindBy(linkText="Forgot password?")
private WebElement forgotPassLink;

@FindBy(xpath="//input[@value='Log in']")
private WebElement loginLink;

public LoginPage(WebDriver driver) {
	PageFactory.initElements(driver,this);

}

public WebElement getEmailTextField() {
	return emailTextField;
}

public WebElement getPasswordTextField() {
	return passwordTextField;
}

public WebElement getRememberMeCheckBox() {
	return rememberMeCheckBox;
}

public WebElement getForgotPassLink() {
	return forgotPassLink;
}

public WebElement getLoginLink() {
	return loginLink;
}

}
