package avalicacaoeliakimenilo.test;



import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import avalicacaoeliakimenilo.pageObject.*;
/**
 * 
 * @author Eliakim e Nilo - avaliação de teste de software.
 * classe com todos os testes cobrados na avaliação na página de login
 *
 */

@FixMethodOrder(MethodSorters.NAME_ASCENDING) 
public class LoginTest extends BaseTest {
	
	private static LoginPO loginPage;
	@Before
	public void preprarTestes() { 
		driver.get("file:///C:/Users/36129382024.2n/Documents/sistema/login.html");
		loginPage = new LoginPO(driver);
	}
	
	@Test
	public void TC001_naoDeveLogarNoSistemaComEmailESenhaVazios() {
		loginPage.inputEmail.sendKeys("");
		loginPage.inputSenha.sendKeys("");
		loginPage.buttonEntrar.click();
		
		String mensagemModal = loginPage.spanMensagem.getText();
		
		assertEquals(mensagemModal, "Informe usuário e senha, os campos não podem ser brancos.");
		
	}
	
	@Test
	public void TC002_naoDeveLogarNoSistemaComEmailESenhaVazios() {

		loginPage.excutarAcaoDeLogar("", "");
		
		String mensagemModal = loginPage.obterMensagem();
				
		assertEquals(mensagemModal, "Informe usuário e senha, os campos não podem ser brancos.");
		
	}
	
	@Test
	public void TC004_naoDeveLogarNoSistemaComEmailESenhaErrados() {
		loginPage.inputEmail.sendKeys("teste");
		loginPage.inputSenha.sendKeys("teste");
		loginPage.buttonEntrar.click();
		
		String mensagemModal = loginPage.spanMensagem.getText();
		
		assertEquals(mensagemModal, "E-mail ou senha inválidos");
	}
	
	@Test
	public void TC007_deveLogarNoSistemaComEmailESenhaCorretos() {
		loginPage.excutarAcaoDeLogar("admin@admin.com", "admin@123");
	
		assertEquals(loginPage.obterTituloDaPagina(), "Controle de Produtos");
	}
	
	

}

