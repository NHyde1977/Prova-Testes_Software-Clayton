package avalicacaoeliakimenilo.pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

/**
 * 
 * @author Eliakim e Nilo - prova de teste de software
 *	
 *base p/ criação das novas pageObjects e todas as pages devem herder dessa classe
 */


public class BasePO {
	
	protected WebDriver driver; 
	
	public BasePO(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

}
