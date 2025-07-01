package computer;


import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import genericUtility.BaseClass;
import genericUtility.ListenerUtility;
import objectRepository.HomePage;

@Listeners(ListenerUtility.class)
public class TC_DWS_011_Test extends BaseClass{
@Test
public void clickOnDesktopFromComputers()
{
	HomePage hp = new HomePage(driver);
	WebElement books = hp.getBooksLink();
	wUtil.mouseHover(driver,books);
	hp.getDesktopsLink().click();
	
	Assert.assertEquals(driver.getTitle(), "Demo Web Shop. Desktops","Desktop page not displayed");
	test.log(Status.PASS,"Desktop page is displayed");
}
}
