package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	@FindBy(partialLinkText="Books")
	private WebElement booksLink;

	@FindBy(xpath="//a[contains(text(),'Computers')][1]")
	private WebElement computersLink;

	@FindBy(partialLinkText="Electronics")
	private WebElement electronicsLinks;

	@FindBy(partialLinkText="Apparel & Shoes")
	private WebElement apparelAndShoesLinks;

	@FindBy(partialLinkText="Digital downloads")
	private WebElement digitalDownloadsLinks;

	@FindBy(partialLinkText="Jewelry")
	private WebElement jewelryLinks;

	@FindBy(partialLinkText="Gift Cards")
	private WebElement giftCardsLinks;
	
	@FindBy(partialLinkText = "Log out")
	private WebElement logOutLink;

	@FindBy(partialLinkText = "Desktops")
	private WebElement desktopsLink;
	
	@FindBy(partialLinkText = "Notebooks")
	private WebElement notebookLink;
	
	@FindBy(partialLinkText = "Accessories")
	private WebElement accessoriesLink;
	
	@FindBy(partialLinkText = "Camera")
	private WebElement cameraLink;

	@FindBy(partialLinkText = "Cell phones")
	private WebElement cellPhoneLink;
	
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	public WebElement getBooksLink() {
		return booksLink;
	}

	public WebElement getComputersLink() {
		return computersLink;
	}

	public WebElement getElectronicsLinks() {
		return electronicsLinks;
	}

	public WebElement getApparelAndShoesLinks() {
		return apparelAndShoesLinks;
	}

	public WebElement getDigitalDownloadsLinks() {
		return digitalDownloadsLinks;
	}

	public WebElement getJewelryLinks() {
		return jewelryLinks;
	}

	public WebElement getGiftCardsLinks() {
		return giftCardsLinks;
	}

	public WebElement getLogOutLink() {
		return logOutLink;
	}

	public WebElement getDesktopsLink() {
		return desktopsLink;
	}

	public WebElement getNotebookLink() {
		return notebookLink;
	}

	public WebElement getAccessoriesLink() {
		return accessoriesLink;
	}
	public WebElement getCameraLink() {
		return cameraLink;
	}

	public WebElement getCellPhoneLink() {
		return cellPhoneLink;
	}


}
