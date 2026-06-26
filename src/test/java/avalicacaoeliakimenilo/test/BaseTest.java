package avalicacaoeliakimenilo.test;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
/***
 * 
 * @author Eliakim e Nilo
 *Classe com o driver web, atualizado em 22/06 e usado nos testes web para a prova.
 */
public class BaseTest {
	/**
	 * 
	 */
	public static WebDriver driver;
	private static final String URL_BASE = "file:///C:/Users/36129382024.2n/Documents/sistema/produtos.html";
	private static final String PATH_DRIVE = "src/test/resources/chromedriver.exe";
	
	@BeforeClass
	public static void iniciar() {
		System.setProperty("webdriver.chrome.driver", PATH_DRIVE);
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(URL_BASE);
	}
	
	@AfterClass
	public static  void finalizar () {
		driver.quit();
	}
}

