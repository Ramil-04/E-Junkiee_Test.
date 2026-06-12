package US_402;

import Utility.BaseDriver;
import Utility.MyFunction;
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class US_40201_PayWithCard_Negative extends BaseDriver {
    @Test
    public void payWithCard_Negative() {

            driver.get("http://shopdemo.fatfreeshop.com/");

            WebElement EbookAddtoCard = driver.findElement(
                    By.xpath("(//*[@class='view_product'])[2]"));
            EbookAddtoCard.click();
            MyFunction.wait(10);

            // iframe-ə keç
            driver.switchTo().frame(driver.findElement(
                    By.cssSelector("iframe.EJIframeV3.EJOverlayV3")));

            WebElement payWithCard = driver.findElement(
                    By.xpath("//*[contains(@class,'Payment-Button') and contains(@class,'CC')]"));
            payWithCard.click();
            MyFunction.wait(15);

            // Pay düyməsi - defaultContent-ə qayıt, sonra yenidən frame-ə keç
            driver.switchTo().defaultContent();
            driver.switchTo().frame(driver.findElement(
                    By.cssSelector("iframe.EJIframeV3.EJOverlayV3")));

            WebElement paybutton = driver.findElement(
                    By.xpath("//*[@class='Pay-Button']"));
            paybutton.click();

            // Xəta mesajını gözlə
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement invalidMessage = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//div[contains(@class,'SnackBar')]")));

            String snackbarTxt = invalidMessage.getText();
            Assert.assertTrue(snackbarTxt.contains("Invalid Email"));
            Assert.assertTrue(snackbarTxt.contains("Invalid Billing Name"));

        WaitQuit();


    }
}
