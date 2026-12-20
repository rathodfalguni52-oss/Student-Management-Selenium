
package com.selenium.SeleniumDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProjectTest{
	WebDriver driver;
	@BeforeMethod
	public void setup()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///D:/OJT%20Project/student_management_website/index.html");
	}
	@Test(priority=3)
    public void addStudent() {

        driver.findElement(By.id("studentName")).sendKeys("Rahul Sharma");
        driver.findElement(By.id("studentEmail")).sendKeys("rahul@gmail.com");
        driver.findElement(By.id("studentCourse")).sendKeys("BCA");
        driver.findElement(By.id("studentAge")).sendKeys("21");
        driver.findElement(By.id("studentStatus")).sendKeys("Active");

        driver.findElement(By.id("submitButton")).click();

        System.out.println("Student Added Successfully");

        driver.quit();
    }

	@Test(priority=2)
	public void verifyURL()
	{
		String url=driver.getCurrentUrl();
		Assert.assertTrue(url.contains("student"));
		System.out.println("URL Verified");
		System.out.println("URL is"+url);
	}

    @Test(priority=1)
    public void checkWebsiteTitle() {

        String title = driver.getTitle();

        Assert.assertTrue(title.contains("Student"));

        System.out.println("Website Title Test Passed");
        System.out.println("Title of website: " + title);

        driver.quit();
    }


    @Test(priority=4)
    public void searchStudent() {

        driver.findElement(By.id("searchInput")).sendKeys("Diya");

        Assert.assertTrue(
            driver.findElement(By.id("studentTableBody"))
                  .getText().contains("Diya")
        );

        System.out.println("Search Student Test Passed");

        driver.quit();
    }

    @Test(priority=5)
    public void searchInvalidStudent() {

        driver.findElement(By.id("searchInput")).sendKeys("UnknownStudent123");

        Assert.assertEquals(
            driver.findElements(By.cssSelector("#studentTableBody tr")).size(), 0
        );

        System.out.println("Invalid Search Test Passed");

        driver.quit();
    }

    @Test(priority=6)
    public void checkTotalStudents() {

        String total = driver.findElement(By.id("totalStudents")).getText();

        Assert.assertTrue(Integer.parseInt(total) >= 0);

        System.out.println("Total Students Test Passed");
        System.out.println("Total Students: " + total);

        driver.quit();
    }

@Test(priority=7)
public void checkActiveStudentCount() {

    String active = driver.findElement(By.id("activeStudents")).getText();

    Assert.assertTrue(Integer.parseInt(active) >= 0);

    System.out.println("Active Student Count Test Passed"+active);

    driver.quit();
}

@Test(priority=8)
public void checkInactiveStudentCount() {

    String inactive = driver.findElement(By.id("inactiveStudents")).getText();

    Assert.assertTrue(Integer.parseInt(inactive) >= 0);

    System.out.println("Inactive Student Count Test Passed"+inactive);

    driver.quit();
}

@Test(priority=9)
public void verifyStudentCourse() {

    String tableData = driver.findElement(By.id("studentTableBody")).getText();

    Assert.assertTrue(tableData.contains("BCA"));

    System.out.println("Student Course Test Passed");

    driver.quit();
}

@Test(priority=10)
public void verifyStudentStatus() {
//    WebDriver driver = new ChromeDriver();
//
//    driver.get("file:///D:/OJT%20Project/student_management_website/index.html");

    String tableData = driver.findElement(By.id("studentTableBody")).getText();

    Assert.assertTrue(tableData.contains("Active"));

    System.out.println("Student Status Test Passed");

    driver.quit();
}

@Test(priority=11)
public void checkEditButtonAvailability() {
//    WebDriver driver = new ChromeDriver();
//
//    driver.get("file:///D:/OJT%20Project/student_management_website/index.html");

    int editButtons = driver.findElements(
        By.cssSelector("button[data-action='edit']")
    ).size();

    Assert.assertTrue(editButtons > 0);

    System.out.println("Edit Button Availability Test Passed");

    driver.quit();
}

}
