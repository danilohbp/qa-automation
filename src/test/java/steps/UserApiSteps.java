package steps;

import api.UserApi;
import models.UserRequest;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;

public class UserApiSteps {

    private final UserApi userApi = new UserApi();
    private UserRequest request;
    private Response response;

    @Dado("que possuo um payload válido de usuário")
    public void quePossuoUmPayloadValidoDeUsuario() {
        request = new UserRequest("Danilo", "QA Engineer");
    }

    @Quando("enviar a requisição para criar usuário")
    public void enviarARequisicaoParaCriarUsuario() {
        response = userApi.createUser(request);
    }

    @Entao("o status code deve ser {int}")
    public void oStatusCodeDeveSer(Integer statusCode) {
        Assertions.assertEquals(statusCode.intValue(), response.statusCode());
    }

    @Entao("o campo {string} deve ser {string}")
    public void oCampoDeveSer(String campo, String valorEsperado) {
        Assertions.assertEquals(valorEsperado, response.jsonPath().getString(campo));
    }
}
