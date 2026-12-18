
package com.selenium.SeleniumDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ProjectTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("file:///D:/OJT%20Project/student_management_website/index.html");

        driver.manage().window().maximize();

        System.out.println("Website Title: " + driver.getTitle());

        // Add Student
        driver.findElement(By.id("studentName")).sendKeys("Rahul Sharma");

        driver.findElement(By.id("studentEmail")).sendKeys("rahul@gmail.com");

        driver.findElement(By.id("studentCourse")).sendKeys("BCA");

        driver.findElement(By.id("studentAge")).sendKeys("21");

        driver.findElement(By.id("studentStatus")).sendKeys("Active");

        driver.findElement(By.id("submitButton")).click();

        System.out.println("Student Added Successfully");

        // Update Student
        driver.findElement(By.cssSelector(
            "button[data-action='edit'][data-id='1']"
        )).click();

        driver.findElement(By.id("studentName")).clear();

        driver.findElement(By.id("studentName")).sendKeys("Updated Student");

        driver.findElement(By.id("submitButton")).click();

        System.out.println("Student Updated Successfully");

        // Search Student
        driver.findElement(By.id("searchInput")).sendKeys("Diya");

        System.out.println("Student Search Completed");

        // Delete Student
        driver.findElement(By.cssSelector(
            "button[data-action='delete'][data-id='2']"
        )).click();

        System.out.println("Student Deleted Successfully");

        // Display Total Students
        String total = driver.findElement(By.id("totalStudents")).getText();

        System.out.println("Total Students: " + total);

//        driver.quit();
    }
}
