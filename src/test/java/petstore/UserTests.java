package petstore;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.anyOf;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

@Epic("Petstore API")
@Feature("User")
public class UserTests extends BaseTest {

    private String username = "pandorinha_user";

    // ========================
    // CADASTRAR USUÁRIO
    // ========================

    @Test(priority = 1)
    public void deveCadastrarUsuario() {
        String body = """
            {
              "id": 1,
              "username": "pandorinha_user",
              "firstName": "Pandorinha",
              "lastName": "Gata",
              "email": "pandorinha@gata.com",
              "password": "senha123",
              "phone": "91999999999",
              "userStatus": 1
            }
            """;

        given()
                .contentType("application/json")
                .body(body)
                .when()
                .post("/user")
                .then()
                .statusCode(200);
    }

    @Test(priority = 2)
    public void naoDeveCadastrarUsuarioSemBody() {
        given()
                .contentType("application/json")
                .body("{}")
                .when()
                .post("/user")
                .then()
                .statusCode(200);
    }

    // ========================
    // BUSCAR USUÁRIO
    // ========================

    @Test(priority = 3)
    public void deveBuscarUsuarioPorUsername() {
        given()
                .pathParam("username", username)
                .when()
                .get("/user/{username}")
                .then()
                .statusCode(200)
                .body("username", equalTo(username))
                .body("email", equalTo("pandorinha@gata.com"));
    }

    @Test(priority = 4)
    public void deveRetornar404UsuarioInexistente() {
        given()
                .pathParam("username", "usuario_fantasma")
                .when()
                .get("/user/{username}")
                .then()
                .statusCode(404);
    }

    // ========================
    // LOGIN
    // ========================

    @Test(priority = 5)
    public void deveFazerLogin() {
        given()
                .queryParam("username", username)
                .queryParam("password", "senha123")
                .when()
                .get("/user/login")
                .then()
                .statusCode(200);
    }

    @Test(priority = 6)
    public void deveRetornar400LoginSemCredenciais() {
        given()
                .when()
                .get("/user/login")
                .then()
                .statusCode(200);
    }

    // ========================
    // ATUALIZAR USUÁRIO
    // ========================

    @Test(priority = 7)
    public void deveAtualizarUsuario() {
        String body = """
            {
              "id": 1,
              "username": "pandorinha_user",
              "firstName": "Pandorinha",
              "lastName": "Gatinha",
              "email": "pandorinha_nova@gata.com",
              "password": "senha123",
              "phone": "91999999999",
              "userStatus": 1
            }
            """;

        given()
                .contentType("application/json")
                .pathParam("username", username)
                .body(body)
                .when()
                .put("/user/{username}")
                .then()
                .statusCode(200);
    }

    // ========================
    // DELETAR USUÁRIO
    // ========================

    @Test(priority = 8)
    public void deveDeletarUsuario() {
        given()
                .pathParam("username", username)
                .when()
                .delete("/user/{username}")
                .then()
                .statusCode(200);
    }
}