package US_401;

import Utility.BaseDriver;
import Utility.MyFunction;
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class US_40101_AddingeBookToCart extends BaseDriver {
    @Test
    public void AddingeBookToCart() {
        driver.get("http://shopdemo.fatfreeshop.com/");
        MyFunction.wait(2);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='column all_tag']//a[text()='Ebook']")));
        WebElement ebook = driver.findElement(By.xpath("//div[@class='column all_tag']//a[text()='Ebook']"));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='column all_tag']//a[text()='Ebook']")));
        ebook.click();
        MyFunction.wait(2);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div/a[@class='EJ-ShopLink']")));
        WebElement addtoCart = driver.findElement(By.xpath("//div[@class='basicDetails']/button"));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='basicDetails']/button")));
        addtoCart.click();

        driver.switchTo().defaultContent();

// Elementi birbaşa axtarı - frame lazım deyil
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Demo eBook')]")));

        WebElement eBookinShoppingCart = driver.findElement(
                By.xpath("//*[contains(text(),'Demo eBook')]"));

        Assert.assertTrue("kitab sebete elave olunmadi.",
                eBookinShoppingCart.getText().equals("Demo eBook"));

        WaitQuit();

    }
}
