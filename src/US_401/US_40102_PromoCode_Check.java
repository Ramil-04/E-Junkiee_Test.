package US_401;

import Utility.BaseDriver;
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class US_40102_PromoCode_Check extends BaseDriver {
    @Test
    public void AddingeBookToCart() throws  Exception{
        driver.get("http://shopdemo.fatfreeshop.com/");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='column all_tag']//a[text()='Ebook']")));
        WebElement ebook = driver.findElement(By.xpath("//div[@class='column all_tag']//a[text()='Ebook']"));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='column all_tag']//a[text()='Ebook']")));
        ebook.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div/a[@class='EJ-ShopLink']")));
        WebElement addToCart =  driver.findElement(By.xpath("//div[@class='basicDetails']/button"));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='basicDetails']/button")));
        addToCart.click();

        driver.switchTo().frame(5);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div/button[text()='Add Promo Code']")));
        WebElement addPromoCode = driver.findElement(By.xpath("//div/button[text()='Add Promo Code']"));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div/button[text()='Add Promo Code']")));
        addPromoCode.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div/input")));
        WebElement addPromoCodeInput = driver.findElement(By.xpath("//div/input"));
        addPromoCodeInput.sendKeys("AAAAA");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div/button[@class='Promo-Apply']")));
        WebElement applyButton = driver.findElement(By.xpath("//div/button[@class='Promo-Apply']"));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div/button[@class='Promo-Apply']")));
        applyButton.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div/span[text()='Invalid promo code']")));
        WebElement invalidPromoCodemssg =  driver.findElement(By.xpath("//div/span[text()='Invalid promo code']"));

        Assert.assertTrue("Error",invalidPromoCodemssg.getText().equals("Invalid promo code"));
        WaitQuit();

    }
}
