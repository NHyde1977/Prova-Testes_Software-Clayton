package avalicacaoeliakimenilo.pageObject;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * 
 * @author Nilo e Eliakim - prova de testes de software.
 * Classe BasePO para rodar o driver 
 * Classe cadastroPO para cadastrar produto(s)
 *
 */

public class CadastroPO extends BasePO{
	
	@FindBy(id = "btn-adicionar")
	public WebElement buttonCriar;
	
	@FindBy(id = "codigo")
	public WebElement inputCodigo;
	
	@FindBy(id = "nome")
	public WebElement inputNome;
	
	@FindBy(id = "quantidade")
	public WebElement inputQuantidade;
	
	@FindBy(id = "valor")
	public WebElement inputValor;
	
	@FindBy(id = "data")
	public WebElement inputData;
	
	@FindBy(id = "btn-salvar")
	public WebElement buttonSalvar;
	
	@FindBy(id = "mensagem")
	public WebElement spanMensagem;
	
	@FindBy(id = "btn-sair")
	public WebElement buttonSair;
	
	
	public CadastroPO(WebDriver driver) {
		
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	public String obterMensagem () {
		return this.spanMensagem.getText();
		}
	
	public void escrever (WebElement input, String texto) {
		input.clear();
		input.sendKeys(texto, Keys.TAB);
	}
	
	public void excutarAcaoDeCadastrar (String codigo, String nome, String quantidade, String valor, String data) {
		buttonCriar.click();
		buttonCriar.click();
		escrever(inputCodigo, codigo);
		escrever(inputNome, nome);
		escrever(inputQuantidade, quantidade);
		escrever(inputValor, valor);
		escrever(inputData, data);

		buttonSalvar.click();

}
	public void excutarAcaoDeSair () {
		buttonCriar.click();
		buttonCriar.click();
		buttonSair.click();


}
	
}

