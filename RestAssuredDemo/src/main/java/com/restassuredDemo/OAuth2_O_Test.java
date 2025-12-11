package com.restassuredDemo;
import static io.restassured.RestAssured.given;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.restassured.path.json.JsonPath;


public class OAuth2_O_Test {
	
	public static void main(String[] args) throws WebDriverException, IOException {
		
//		WebDriver driver = new SafariDriver();
//		driver.get("https://accounts.google.com/o/oauth2/v2/auth?scope=https://www.googleapis.com/auth/userinfo.email&auth_url=https://accounts.google.com/o/oauth2/v2/auth&client_id=692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com&response_type=code&redirect_uri=https://rahulshettyacademy.com/getCourse.php");
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
//		WebElement email = driver.findElement(By.id("identifierId"));
//		WebElement next = driver.findElement(By.xpath("//span[text()=\"Next\"]"));
//		WebElement password = driver.findElement(By.xpath("//input[@type=\"password\"]"));
//		
//		
//		wait.until(ExpectedConditions.visibilityOf(email));
//		email.sendKeys("kanhaautomation200");
//		TakesScreenshot src = (TakesScreenshot) driver;
//		File fis = new File("/Users/kanhaiya/Desktop/JavaCode/RestAssuredDemo/src/main/java/files/screenshots/sc1.png");
//		FileUtils.copyFile(src.getScreenshotAs(OutputType.FILE),fis);
//		wait.until(ExpectedConditions.visibilityOf(next));
//		next.click();
//		wait.until(ExpectedConditions.visibilityOf(password));
//		password.sendKeys("xxxxx");
//		wait.until(ExpectedConditions.visibilityOf(next));
//		next.click();
//		WebElement cont = driver.findElement(By.xpath("//span[text()='Continue']"));
//		wait.until(ExpectedConditions.visibilityOf(cont));
//		cont.click();
		String url = "https://rahulshettyacademy.com/getCourse.php?code=4%2F0ATX87lMJhK2qIuFKy8XHD8a9khppX_s7QOLaaOjvDo73hZNef99V3NxdRZfAsq0dwX0iYg&scope=email+https%3A%2F%2Fwww.googleapis.com%2Fauth%2Fuserinfo.email+openid&authuser=0&prompt=consent";
		String partialCode = url.split("code=")[1];
		String code = partialCode.split("&scope")[0];
		System.out.println(code);
		
		
		
		HashMap<String,String> queryParams = new HashMap<>();
		queryParams.put("code", code);
		queryParams.put("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com");
		queryParams.put("client_secret", "erZOWM9g3UtwNRj340YYaK_W");
		queryParams.put("redirect_uri", "https://rahulshettyacademy.com/getCourse.php");
		queryParams.put("grant_type", "authorization_code");
		
		String accessTokenRes = given().urlEncodingEnabled(false)
				.queryParams(queryParams)
		.when().log().all()
		.post("https://www.googleapis.com/oauth2/v4/token")
		.asString();
		
		System.out.println(accessTokenRes);
		JsonPath js = new JsonPath(accessTokenRes);
		String access_token = js.getString("access_token");
		
		String response = given().queryParam("access_token", access_token)
		.when().log().all()
		.get("https://rahulshettyacademy.com/getCourse.php")
		.asString();
		
		System.out.println(response);
	}

}
