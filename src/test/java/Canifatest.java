import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Canifatest {
    @Test
    public void Themsanvogio(){
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();
        driver.get("https://canifa.com/");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"app\"]/header/div/div[2]/div[2]/input"))).click();
        WebElement nhap = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"search-popup__form-input\"]")));
        nhap.sendKeys("ao phong");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"app\"]/div[7]/div[2]/div[2]/div[2]/div[4]/div/div/div[1]/div[3]"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='110']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"app\"]/div[14]/div/div/div[3]/div/button"))).click();
    }
}
