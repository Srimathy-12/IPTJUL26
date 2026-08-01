package org.Jul28junit;



import org.jspecify.annotations.Nullable;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.FixMethodOrder;
import org.junit.Ignore;
import org.junit.Test;
import org.junit.runners.MethodSorters;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class Test1 extends HelperClass {
	//convert method from private to public
	//assertTrue--condition check true/false--(boolean)
	@Test
	public void get_title() {
		String appTitle = getAppTitle();
		Assert.assertTrue(appTitle.startsWith("I"));//true
		System.out.println("title validated");
	}
	@Ignore
	@Test
	public void get_url() {//need to change return in helper class then here we ll get return type
		String appUrl = getAppUrl();
		Assert.assertTrue(appUrl.contains("wwww")); //fail
		System.out.println("Url validated");
	}
	@Test
	public void search() {
		WebElement email = driver.findElement(By.name("email"));
		email.sendKeys("sripraisy2000@gmail.com");
	
		//asserteqaul ll compare that actual value and expected value
		String actualValue = email.getAttribute("value");
		Assert.assertEquals("sripraisy2000@gmail.com", actualValue);// true
		
		System.out.println("email is validated");
		
		WebElement password = driver.findElement(By.name("pass"));
		password.sendKeys("Srimz@1812");
		
		Assert.assertEquals("Srimz@1212", password.getAttribute("value"));//fail
		
		System.out.println("password validated");
		
		driver.findElement(By.xpath("//div[@aria-label='Log in']")).click();
	
	}
	@BeforeClass //use static for both before class & after class
	public static void bfr_class() {
		browserlaunch();
		windowMax();
		launchApp("https://www.instagram.com/");
	}
	@AfterClass
	public static void aft_class() {
		browserClose();
	}
	@Before
	public void before() {
		getTime();
	}
	@After
	public void after() {
		getTime();
	}

}
