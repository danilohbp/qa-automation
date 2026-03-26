package steps;

import core.ConfigReader;
import core.DriverFactory;
import pages.InventoryPage;
import pages.LoginPage;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.jupiter.api.Assertions;

public class LoginSteps {

    private LoginPage loginPage;
    private InventoryPage inventoryPage;

    @Dado("que o usuário acessa a tela de login")
    public void queOUsuarioAcessaATelaDeLogin() {
        System.out.printf("Base URL: chegou aqui!!");
        String baseUrl = ConfigReader.get("baseUrl");


        if (baseUrl == null || baseUrl.trim().isEmpty()) {
            throw new IllegalStateException("baseUrl não configurada no config.properties");
        }

        System.out.println("BASE URL: " + baseUrl);

        loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.open(baseUrl);
    }

    @Quando("informar usuário {string} e senha {string}")
    public void informarUsuarioESenha(String usuario, String senha) {
        loginPage.fillUsername(usuario)
                .fillPassword(senha)
                .clickLogin();
    }

    @Entao("deve visualizar a página de produtos")
    public void deveVisualizarAPaginaDeProdutos() {
        inventoryPage = new InventoryPage(DriverFactory.getDriver());

        Assertions.assertEquals(
                "Products",
                inventoryPage.getTitle(),
                "Título da página não corresponde ao esperado"
        );
    }

    @Entao("deve visualizar a mensagem de erro contendo {string}")
    public void deveVisualizarAMensagemDeErroContendo(String mensagemEsperada) {
        Assertions.assertTrue(
                loginPage.getErrorMessage().contains(mensagemEsperada),
                "Mensagem de erro não contém o texto esperado"
        );
    }
}
