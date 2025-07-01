package genericUtility;


import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;
/**
 * @author Vidya
 */
public class WebDriverUtility {

	/**
	 * This method is used to maximize the window
	 * @param driver
	 */
	public void maximize(WebDriver driver)
	{
		driver.manage().window().maximize();
	}
	
	public void mouseHover(WebDriver driver,WebElement element)
	{
		Actions act = new Actions(driver);
		act.moveToElement(element).perform();
	}
	
	public void clickAndHold(WebDriver driver,WebElement element)
	{
		Actions act = new Actions(driver);
		act.clickAndHold(element).perform();
	}
	
	public void rightClick(WebDriver driver,WebElement element)
	{
		Actions act = new Actions(driver);
		act.contextClick(element).perform();
	}
	
	public void dragAndDrop(WebDriver driver,WebElement srcelement,WebElement destelement)
	{
		Actions act = new Actions(driver);
		act.dragAndDrop(srcelement,destelement).perform();;
	}
	
	public void doubleClick(WebDriver driver,WebElement element)
	{
		Actions act = new Actions(driver);
		act.doubleClick(element).perform();;
	}
	
	public void selectByIndex(WebElement element,int index)
	{
		Select sel = new Select(element);
		sel.selectByIndex(index);
		
	}
	public void selectByValue(WebElement element,String value)
	{
		Select sel = new Select(element);
		sel.selectByValue(value);
	}
	
	public void selectByVisibleText(WebElement element,String text)
	{
		Select sel = new Select(element);
		sel.selectByVisibleText(text);
	}
	
	public List<String> getAllOptions(WebElement element)
	{
		Select sel = new Select(element);
		List<WebElement> allOptions = sel.getOptions();
		List<String> option = new ArrayList<String>();
		for(WebElement opt : allOptions)
		{
			option.add(opt.getText());
		}
		return option;
	}
	
	public void switchToFrame(WebDriver driver, int index)
	{
		driver.switchTo().frame(index);
	}
	
	public void switchToFrame(WebDriver driver, String nameOrId)
	{
		driver.switchTo().frame(nameOrId);
	}
	
	public void switchToFrame(WebDriver driver, WebElement element)
	{
		driver.switchTo().frame(element);
	}
	

	public void switchBackToMainPage(WebDriver driver)
	{
		driver.switchTo().defaultContent();
	}
	
	public Alert switchToAlert(WebDriver driver)
	{
		return driver.switchTo().alert();
		
	}
	public void switchToWindow(WebDriver driver,String expurl)
	{
		Set<String> allIds = driver.getWindowHandles();
		for(String id:allIds)
		{
		   driver.switchTo().window(id);
		  String acturl= driver.getCurrentUrl();
		  if(acturl.contains(expurl))
			  break;
		}
		
	}
	
	public void getPhoto(WebDriver driver) throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		JaveUtility jUtil = new JaveUtility();
		
		File dest = new File("./Screenshots/"+jUtil.getSystemTime()+".png");
		FileHandler.copy(src, dest);
	}
	
	public void jsScroll(WebDriver driver,int x,int y)
	{
		JavascriptExecutor js =(JavascriptExecutor)driver;
		js.executeScript("window.scrollTo("+x+","+y+")");
	}
}
