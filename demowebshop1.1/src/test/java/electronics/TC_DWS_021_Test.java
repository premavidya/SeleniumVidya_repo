package electronics;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import genericUtility.BaseClass;

import objectRepository.HomePage;

public class TC_DWS_021_Test extends BaseClass {
@Test
public void clickOnCameraFromElectronics()
{
	ExtentTest test = eReport.createTest("clickOnCameraFromElectronics");
	test.log(Status.INFO, "Log in is completed");
	HomePage hp = new HomePage(driver);
	WebElement electronics = hp.getElectronicsLinks();
	
	wUtil.mouseHover(driver, electronics);
	hp.getCameraLink().click();
	Assert.assertEquals(driver.getTitle(),"Demo Web Shop. Camera, photo","Camera page is not displayed");
	test.log(Status.PASS, "Camera page is Displayed");
	
}
}
