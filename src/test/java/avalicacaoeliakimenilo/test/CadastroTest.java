package avalicacaoeliakimenilo.test;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import avalicacaoeliakimenilo.pageObject.*;


/**
 * 
 * @author Ealiakim e Ni
 * classe com todos os testes cobrados na avaliação na página de cadastrado de produtos
 *
 */

@FixMethodOrder(MethodSorters.NAME_ASCENDING) 
public class CadastroTest extends BaseTest {
	
	private static CadastroPO cadastroPage ;
	
	@Before
	public void preprarTestes() {
		driver.get("file:///C:/Users/36129382024.2n/Documents/selenium-lab-main/sistema/produtos.html");
		cadastroPage = new CadastroPO(driver);

		}
	
	@Test
	public void TC001_naoDeveCadastrarProdutoNoSistema() {
		cadastroPage.buttonCriar.click();
		cadastroPage.buttonCriar.click();
		cadastroPage.inputCodigo.sendKeys("");
		cadastroPage.inputNome.sendKeys("");
		cadastroPage.inputQuantidade.sendKeys("");
		cadastroPage.inputValor.sendKeys("");
		cadastroPage.inputData.sendKeys("");
		cadastroPage.buttonSalvar.click();
		
		
		String mensagemModal = cadastroPage.spanMensagem.getText();
		
		assertEquals(mensagemModal, "Todos os campos são obrigatórios para o cadastro!");
	
}
	@Test
	public void TC002_DeveCadastrarProdutoNoSistema() {
		cadastroPage.buttonCriar.click();
		cadastroPage.buttonCriar.click();
		cadastroPage.inputCodigo.sendKeys("01");
		cadastroPage.inputNome.sendKeys("Blusa");
		cadastroPage.inputQuantidade.sendKeys("1");
		cadastroPage.inputValor.sendKeys("20.00");
		cadastroPage.inputData.sendKeys("22/06/2026");
		cadastroPage.buttonSalvar.click();	

	
}
	
	@Test
	public void TC003_DeSairdaTelaDeCadastro() {
		cadastroPage.buttonCriar.click();
		cadastroPage.buttonCriar.click();
		cadastroPage.buttonSair.click();


	
}
}

