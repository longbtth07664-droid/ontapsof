import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.swing.*;
import java.time.Duration;

public class vitimex {
    @Test
    public void themsanpham() throws InterruptedException{

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();
        JavascriptExecutor js = (JavascriptExecutor) driver;

        driver.get("https://vitimex.com.vn/");
        Thread.sleep(10000);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='ÁO NAM']"))).click();
        Thread.sleep(3000);
        js.executeScript("window.scrollBy(0,500)");
        WebElement sanpham = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"collection-page\"]/div[1]/div[7]/div/div/div/div[1]/div/div[2]/div/div[1]/a")));
        new Actions(driver).moveToElement(sanpham).perform();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"collection-page\"]/div[1]/div[7]/div/div/div/div[1]/div/div[2]/div/div[1]/div[4]/div/button[1]/span"))).click();

    }

}
