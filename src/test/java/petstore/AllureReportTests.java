package petstore;

import io.qameta.allure.*;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

@Epic("Petstore API")
@Feature("Allure Report Demo")
public class AllureReportTests extends BaseTest {

    // ========================
    // TESTES QUE PASSAM
    // ========================

    @Test(priority = 1)
    @Story("Cadastrar pet")
    @Description("Valida cadastro completo da Pandorinha")
    @Severity(SeverityLevel.CRITICAL)
    public void deveCadastrarPet() {
        String body = """
            {
              "id": 99999,
              "name": "Pandorinha",
              "photoUrls": ["https://foto.com/pandorinha.jpg"],
              "status": "available"
            }
            """;

        given()
                .contentType("application/json")
                .body(body)
                .when()
                .post("/pet")
                .then()
                .statusCode(200)
                .body("name", equalTo("Pandorinha"))
                .body("status", equalTo("available"));
    }

    @Test(priority = 2)
    @Story("Buscar pet")
    @Description("Valida busca da Pandorinha pelo ID")
    @Severity(SeverityLevel.NORMAL)
    public void deveBuscarPetPorId() {
        given()
                .pathParam("petId", 99999)
                .when()
                .get("/pet/{petId}")
                .then()
                .statusCode(200)
                .body("id", equalTo(99999));
    }

    @Test(priority = 3)
    @Story("Buscar pet")
    @Description("Valida busca de pets com status available")
    @Severity(SeverityLevel.NORMAL)
    public void deveBuscarPetPorStatus() {
        given()
                .queryParam("status", "available")
                .when()
                .get("/pet/findByStatus")
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0));
    }

    @Test(priority = 4)
    @Story("Atualizar pet")
    @Description("Valida atualização do status da Pandorinha")
    @Severity(SeverityLevel.NORMAL)
    public void deveAtualizarPet() {
        String body = """
            {
              "id": 99999,
              "name": "Pandorinha Atualizada",
              "photoUrls": ["https://foto.com/pandorinha.jpg"],
              "status": "pending"
            }
            """;

        given()
                .contentType("application/json")
                .body(body)
                .when()
                .put("/pet")
                .then()
                .statusCode(200)
                .body("status", equalTo("pending"));
    }

    // ========================
    // TESTES NEGATIVOS
    // ========================

    @Test(priority = 5)
    @Story("Buscar pet")
    @Description("Valida retorno 404 para pet inexistente")
    @Severity(SeverityLevel.MINOR)
    public void deveRetornar404PetInexistente() {
        given()
                .pathParam("petId", 000000)
                .when()
                .get("/pet/{petId}")
                .then()
                .statusCode(404);
    }

    @Test(priority = 6)
    @Story("Buscar pet")
    @Description("Valida retorno 400 para ID inválido")
    @Severity(SeverityLevel.MINOR)
    public void deveRetornar404IdInvalido() {
        given()
                .pathParam("petId", "abc")
                .when()
                .get("/pet/{petId}")
                .then()
                .statusCode(404);
    }

    // ========================
    // DELETAR
    // ========================

    @Test(priority = 7)
    @Story("Deletar pet")
    @Description("Valida deleção da Pandorinha")
    @Severity(SeverityLevel.CRITICAL)
    public void deveDeletarPet() {
        given()
                .pathParam("petId", 99999)
                .when()
                .delete("/pet/{petId}")
                .then()
                .statusCode(200);
    }
}