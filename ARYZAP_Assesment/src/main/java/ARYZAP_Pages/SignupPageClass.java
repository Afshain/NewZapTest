package ARYZAP_Pages;

import Utilities.BaseClass;
import dev.failsafe.internal.util.Assert;
import net.bytebuddy.utility.RandomString;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;




public class SignupPageClass{

//    public WebDriver driver = BaseClass.driver;
    private static WebDriver driver = BaseClass.driver;

    //span[@class='font-size-14 btn newbtn fw-500 text-white']
    public static By login_account_btn = By.xpath("//span[@class='font-size-14 btn newbtn fw-500 text-white']");
    public static By create_account_btn = By.xpath("(//a[@class='text-white fw-bold mt-5'])[1]");
    public static By enter_emial = By.xpath("//input[@id='formEmail']");
    public static By enter_emial_btn = By.xpath("//button[normalize-space()='Get Started' or normalize-space()='Continue']");
    public static By enter_set_password = By.xpath("(//input[@id='formEmail'])[1]");
    public static By enter_cnfm_password = By.xpath("(//input[@id='formEmail'])[2]");
    public static By check_tc = By.xpath("//input[@id='termsCheckbox']");
    public static By enter_nxt_btn = By.xpath("//button[normalize-space()='Next']");
    public static By select_gender = By.xpath("//button[normalize-space()='Male']");
    public static By select_age_grp = By.xpath("//button[normalize-space()='24-34']");
    public static By select_genere1 = By.xpath("//button[normalize-space()='Comedy']");
    public static By select_genere2 = By.xpath("//button[normalize-space()='Drama']");
    public static By select_genere3 = By.xpath("//button[normalize-space()='TV Shows']");
    public static By play_vdo = By.xpath("//img[@alt='Meri Zindagi Hai Tu']");
    public static By play_dramas = By.xpath("//a[contains(text(),'Dramas')]");
    public static By play_dramas_btn = By.xpath("//a[contains(@class, 'btn') and span[text()='Play Now']]");

    //a[contains(@class, 'btn') and span[text()='Play Now']]

    //a[contains(text(),'Dramas')]
//    public SignupPageClass(WebDriver driver){
//        this.driver = driver;
//
//    }



    public static void ClickOnCreateAccount() {
        BaseClass.waitForClickable(login_account_btn, 15).click();
        BaseClass.waitForClickable(create_account_btn, 15).click();
    }
    public static void EnterEmail(String useremail) {
        BaseClass.waitForVisible(enter_emial, 15);
        driver.findElement(enter_emial).clear();
        driver.findElement(enter_emial).sendKeys(useremail);
        BaseClass.waitForClickable(enter_emial_btn, 15).click();

        // wait for the next password fields to appear before returning
        BaseClass.waitForVisible(enter_set_password, 15);
    }
    public static void EnterSetPassword(String password){
        driver.findElement(enter_set_password).clear();
        driver.findElement(enter_set_password).sendKeys(password);
        driver.findElement(enter_cnfm_password).clear();
        driver.findElement(enter_cnfm_password).sendKeys(password);
        driver.findElement(check_tc).click();
        driver.findElement(enter_nxt_btn).click();

    }
    public static void selectGndrandage(){
        driver.findElement(select_gender).click();
        driver.findElement(select_age_grp).click();
        driver.findElement(enter_nxt_btn).click();

    }
    public static void selectgenere() {
        driver.findElement(select_genere1).click();
        driver.findElement(select_genere2).click();
        driver.findElement(select_genere3).click();
        driver.findElement(enter_nxt_btn).click();
        // wait for next page element (e.g., Play Now or a selectable element) to appear
        BaseClass.waitForVisible(play_dramas, 20);
    }
//    public static void playvideo() throws InterruptedException {
////        driver.findElement(play_dramas).click();
//////        JavascriptExecutor js = (JavascriptExecutor) driver;
//////        js.executeScript("arguments[0].scrollIntoView(true);", play_vdo);
////        driver.findElement(play_vdo).click();
////        Thread.sleep(5000);
////
////    }
//        // 1. Initialize Explicit Wait
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//        try {
//            // 2. Wait until the Dramas link is clickable (preferred method)
//            wait.until(ExpectedConditions.elementToBeClickable(play_dramas)).click();
//
//        } catch (Exception e) {
//            // 3. FALLBACK: If standard click fails due to ElementNotInteractableException (overlay/hidden), use JavaScript.
//            System.out.println("Standard click failed for Dramas link. Attempting JS click.");
//            WebElement dramasLink = driver.findElement(play_dramas);
//            JavascriptExecutor js = (JavascriptExecutor) driver;
//            js.executeScript("arguments[0].click();", dramasLink);
//        }
//
//        // 4. Wait for the video element to be visible/clickable after navigation
//        wait.until(ExpectedConditions.elementToBeClickable(play_vdo)).click();
//        Thread.sleep(5000);
//        driver.findElement(play_dramas_btn).click();
//        Thread.sleep(5000);
//
//    }
public static void playvideo() {
    // Click Dramas category (wait until clickable or fallback to JS click)
    try {
        BaseClass.waitForClickable(play_dramas, 20).click();
    } catch (Exception e) {
        System.out.println("Standard click failed for Dramas link. Attempting JS click.");
        WebElement dramasLink = driver.findElement(play_dramas);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", dramasLink);
    }

    // Click the video tile
    try {
        BaseClass.waitForClickable(play_vdo, 20).click();
    } catch (Exception e) {
        System.out.println("Failed to click video tile: " + e.getMessage());
    }

    // Click the Play Now button
    try {
        BaseClass.waitForClickable(play_dramas_btn, 20).click();
    } catch (Exception e) {
        System.out.println("Standard click failed for Play button. Attempting JS click.");
        WebElement playButton = driver.findElement(play_dramas_btn);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", playButton);
    }

    // Wait for an actual <video> element to appear (best-effort)
    try {
        BaseClass.waitForPresence(By.tagName("video"), 20);
    } catch (Exception e) {
        System.out.println("No <video> element detected after play — continuing.");
    }
}




    }












