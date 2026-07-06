package com.automationexercise.base;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver)
    {
        this.driver=driver;
        wait =new WebDriverWait(driver,Duration.ofSeconds(50));
    }

    protected WebElement find(By locator)
    {
        return driver.findElement(locator);
    }

    protected List<WebElement> findAll(By locator)
    {
        return driver.findElements(locator);
    }


    protected void click(By locator)
    {
        waitForClickable(locator).click();
    }

    protected void type(By locator , String text)
    {
        WebElement element =waitForVisbility(locator);

        element.clear();

        element.sendKeys(text);
    }

    protected String getText(By locator )
    {
        return waitForVisbility(locator).getText();
    }

    protected void selectByVisibleText(By locator, String text)
    {
        new Select(find(locator)).selectByVisibleText(text);
    }

    protected Boolean isDisplayed(By locator)
    {
        return waitForVisbility(locator).isDisplayed();
    }

    protected WebElement waitForVisbility(By locator)
    {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitForClickable(By locator) {
        return wait.until(
                ExpectedConditions.elementToBeClickable(locator));
    }

    protected void hoverOver(WebElement element) {
        new Actions(driver)
                .moveToElement(element)
                .perform();
    }



    protected void scrollToElement(WebElement element)
    {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                element);
    }

    protected void removeAdvertisements() {

        ((JavascriptExecutor) driver).executeScript(
                "document.querySelectorAll('iframe').forEach(e => e.remove());" +
                        "document.querySelectorAll('ins').forEach(e => e.remove());");
    }



}
