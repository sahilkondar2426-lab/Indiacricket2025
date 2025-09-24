package indiacricket_pp;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class loginpage_java {
@Test
public void loginpage() {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.prokabaddi.com/teams/puneri-paltan-profile-7");
	driver.close();
}
}

