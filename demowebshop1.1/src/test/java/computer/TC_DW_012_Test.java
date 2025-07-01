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
public class TC_DW_012_Test extends BaseClass {
@Test
public void clickOnNotebookFromComputers()
{
	HomePage hp = new HomePage(driver);

	WebElement computer = hp.getComputersLink();
	wUtil.mouseHover(driver,computer);
	hp.getNotebookLink().click();
	
	Assert.assertEquals(driver.getTitle(), "Demo Web Shop. Notebooks","Notebooks page not displayed");
	test.log(Status.PASS,"Notebooks page is displayed");

}

}
