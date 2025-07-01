package electronics;



import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import genericUtility.BaseClass;
import genericUtility.ListenerUtility;
import objectRepository.HomePage;

@Listeners(ListenerUtility.class)
public class TC_DWS_020_Test extends BaseClass {
@Test
public void clickOnElectronics()
{
	HomePage hp = new HomePage(driver);
	hp.getElectronicsLinks().click();
	Assert.assertEquals(driver.getTitle(),"Demo Web Shop. Electronics");
	test.log(Status.PASS, "Electronic page is Displayed");
	
}
}
