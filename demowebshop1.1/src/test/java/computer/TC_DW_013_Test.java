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
public class TC_DW_013_Test extends BaseClass {
@Test
public void clickOnAccessoriesFromComputers()
{
	HomePage hp = new HomePage(driver);
	WebElement books = hp.getBooksLink();
	wUtil.mouseHover(driver,books);
	hp.getAccessoriesLink().click();
	
	Assert.assertEquals(driver.getTitle(), "Demo Web Shop. Accessories","Accessories page not displayed");
	test.log(Status.PASS,"Accessories page is displayed");

}

}
