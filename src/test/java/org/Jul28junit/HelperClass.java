package org.Jul28junit;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HelperClass {
	
	public static WebDriver driver;
	public static WebDriverWait wait;
	public static Actions a;
	
	public static void browserlaunch() {
		driver =new ChromeDriver();

	}
	public static void windowMax() {
		driver.manage().window().maximize();

	}
	public static void launchApp(String url) {
		
		driver.get(url);
	
	}
	public static void implicitWait(int sec) {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(sec));
		
	}
	public static void sendText(WebElement ele, String text) {
		
		ele.sendKeys(text);
		
	}
	public static void btnClick(WebElement ele) {
		
		ele.click();
		
	}
	public static void browserClose() {
		driver.quit();

	}
	public static void getWaitforClick(WebElement ele) {
		
		wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(ele));
		
	}
	public static void getWaitforVisibility(By locator) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

	}
	
	public static void dragDrop(WebElement source, WebElement target) {
		a=new Actions(driver);
		a.dragAndDrop(source, target).perform();

	}
	public static void mouseHover(WebElement ele) {
		a.moveToElement(ele).perform();

	}
	public static void pageRefresh() {
		driver.navigate().refresh();

	}
	public static String dataRead(String fileName, String sheetName, int rowNum, int cellNum) throws IOException {
		
		File f =new File("C:\\Users\\SANDHYA\\Downloads\\eclipse-jee-2026-03-R-win32-x86_64\\eclipse\\666\\Day1frameworks\\src\\test\\resources\\Test data\\"+fileName+".xlsx");
		FileInputStream fis=new FileInputStream(f);
		
		XSSFWorkbook book=new XSSFWorkbook(fis);
		
		Sheet sheet = book.getSheet(sheetName);
		
		Row row = sheet.getRow(rowNum);
		
		Cell cell = row.getCell(cellNum);
		
		int cellType = cell.getCellType();
		
		String value=""; //can get access from all
		
		if(cellType == 1) {
			value = cell.getStringCellValue();
		}
		else if(DateUtil.isCellDateFormatted(cell)) {
			Date date = cell.getDateCellValue();
		
		SimpleDateFormat sdf= new SimpleDateFormat("dd-MM-yyyy");
		value = sdf.format(date);
		}
		
		else	{
			double number = cell.getNumericCellValue();
			//type casting 
			long l=(long) number;
			}
		return value;	
}
	public static void getTime() {
		Date d=new Date();
		System.out.println(d);
	}
	public static String getAppTitle() {
		String title = driver.getTitle();
		return title;
		
	}
	public static String getAppUrl() {
		String Url = driver.getCurrentUrl();
		return Url;
		
	}
}
