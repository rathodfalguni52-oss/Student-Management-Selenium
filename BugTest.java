
package com.selenium.SeleniumDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BugTest {
    WebDriver driver;

    String url =
    "file:///D:/OJT%20Project/student_management_website/index.html";

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(url);
    }

    @Test
    public void wrongWebsiteTitleTest() {

        String actualTitle = driver.getTitle();

        // Deliberately incorrect expected title
        Assert.assertEquals(actualTitle, "Wrong Website");
    }

    @Test
    public void wrongStudentCountTest() {

        int actualCount = driver.findElements(
            By.cssSelector("#studentTableBody tr")).size();

        // Deliberately incorrect expected count
        Assert.assertEquals(actualCount, 999);
    }

    @Test
    public void wrongButtonTextTest() {

        String actualText = driver.findElement(
            By.id("submitButton")).getText();

        // Deliberately incorrect expected text
        Assert.assertEquals(actualText, "Delete Student");
    }

    @Test
    public void wrongSummaryCountTest() {

        String actualCount = driver.findElement(
            By.id("totalStudents")).getText();

        // Deliberately incorrect expected value
        Assert.assertEquals(actualCount, "999");
    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }

}
