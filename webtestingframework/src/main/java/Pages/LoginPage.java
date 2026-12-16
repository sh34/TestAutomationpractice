package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import DriverManeger.WebDriverManeger;

public class LoginPage {

    private WebDriver driver;

    public LoginPage() {
        this.driver = WebDriverManeger.getDriver();
        PageFactory.initElements(driver, this);
    }

    // Page Heading
    @FindBy(tagName = "h1")
    private WebElement loggedInSuccessfullyHeader;

    // Success Message
    @FindBy(xpath = "//strong[contains(text(),'Congratulations')]")
    private WebElement successMessage;

    // Logout Button
    @FindBy(linkText = "Log out")
    private WebElement logoutButton;

    // Top Menu
    @FindBy(linkText = "HOME")
    private WebElement homeMenu;

    @FindBy(linkText = "PRACTICE")
    private WebElement practiceMenu;

    @FindBy(linkText = "COURSES")
    private WebElement coursesMenu;

    @FindBy(linkText = "AI WORKSHOP")
    private WebElement aiWorkshopMenu;

    @FindBy(linkText = "BLOG")
    private WebElement blogMenu;

    @FindBy(linkText = "CONTACT")
    private WebElement contactMenu;

    // Getters

    public WebElement getLoggedInSuccessfullyHeader() {
        return loggedInSuccessfullyHeader;
    }

 
    public WebElement getLogoutButton() {
        return logoutButton;
    }

    public WebElement getHomeMenu() {
        return homeMenu;
    }

    public WebElement getPracticeMenu() {
        return practiceMenu;
    }

    public WebElement getCoursesMenu() {
        return coursesMenu;
    }

    public WebElement getAiWorkshopMenu() {
        return aiWorkshopMenu;
    }

    public WebElement getBlogMenu() {
        return blogMenu;
    }

    public WebElement getContactMenu() {
        return contactMenu;
    }
    
   
}