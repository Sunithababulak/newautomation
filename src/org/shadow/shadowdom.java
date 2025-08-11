package org.shadow;

//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


public class shadowdom {
	static WebDriver driver= new ChromeDriver();
	public static void main(String[] args) throws InterruptedException {
		
		ChromeOptions options=new ChromeOptions();
		options.addArguments("user-data-dir=C:/Users/HP/AppData/Local/Google/Chrome/User Data/Default");
		        options.addArguments("--start-maximized");
//		        WebDriver driver = new ChromeDriver(options);
		        options.addArguments("profile-directory=Default"); // or "Default"

		        driver.get("https://www.google.com");
		
				
//		driver.get("chrome://settings/appearance");
//		WebElement element=driver.findElement(By.xpath(	"//settings-ui"))
//				.getShadowRoot().findElement(By.cssSelector("settings-main"))
//				.getShadowRoot().findElement(By.cssSelector("settings-basic-page"))
////				.getShadowRoot().findElement(By.cssSelector("settings-section"))
//				.getShadowRoot().findElement(By.cssSelector("settings-appearance-page"))
////				.getShadowRoot().findElement(By.cssSelector("settings-animated-pages"))
//				.getShadowRoot().findElement(By.cssSelector("settings-toggle-button"))
//				.getShadowRoot().findElement(By.cssSelector("cr-toggle"));
//				Thread.sleep(3000);
//				element.click();
//				Thread.sleep(5000);
//				driver.close();
//		
//				driver.get("http://www.google.com");
				
//			open a tab search a shortcut
//				JavascriptExecutor js=(JavascriptExecutor)driver;
//						js.executeScript("window.open()");
//						ArrayList<String> tabs=new ArrayList<String>(driver.getWindowHandles());						
//						driver.switchTo().window(tabs.get(1));
//						driver.switchTo().window(tabs.get(0));
//				List<WebElement> frames=driver.findElements(By.tagName("iframe"));
//				System.out.println(frames.size());
//				WebElement element=driver.findElement(By.xpath(	"//ntp-app")).findElement(By.xpath("//*[@id=\"container\"]/div[2]/a"));
//				Thread.sleep(3000);
//				element.click();
//				Thread.sleep(5000);
//				driver.close();
				
//				driver.get("chrome://downloads/");
//		          JavascriptExecutor jse = (JavascriptExecutor) driver; 
//		          WebElement search_box = (WebElement) jse.executeScript("return document.querySelector('downloads-manager')"
//		          		+ ".shadowRoot.querySelector('downloads-toolbar#toolbar')"
//		          		+ ".shadowRoot.querySelector('cr-toolbar#toolbar')"
//		          		+ ".shadowRoot.querySelector('cr-toolbar-search-field#search')"
//		          		+ ".shadowRoot.querySelector('div#searchTerm input#searchInput')");
//		          String js = "arguments[0].setAttribute('value','pdf')";
//		          ((JavascriptExecutor) driver).executeScript(js, search_box);

		         
//		          <!-- https://mvnrepository.com/artifact/io.github.sukgu/automation -->
//		        	  <dependency>
//		        	      <groupId>io.github.sukgu</groupId>
//		        	      <artifactId>automation</artifactId>
//		        	      <version>0.0.4</version>
//		        	  </dependency>

		
		
		
				
	}
}