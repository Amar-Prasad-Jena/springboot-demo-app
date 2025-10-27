package com.extension.com.extension;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.google.common.collect.DiscreteDomain;

@RestController
public class Service {
	@RequestMapping("/hello")
	public static String helloPrint() {
		System.out.println("Welcome Springboot");
		return "<h1>Welcome Springboot<h2>";
	}
	@PostMapping("/run-selenium")
	public void runSeleniumCode() {
		System.out.println("Run :- runSeleniumCode");
		WebDriver driver = new ChromeDriver();
		driver.get("https://mail.apmosys.com/webmail/");
		System.out.println("Open Apmosys Mail");
				
	}
}
