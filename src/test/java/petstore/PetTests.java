package petstore;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

@Epic("Petstore API")
@Feature("Pet")
public class PetTests extends BaseTest {

    @Test(priority = 1)
    @Story("Cadastrar pet")
    public void deveCadastrarNovoPet() {
        String body = """
            {
              "id": 12345,
              "name": "Pandorinha",
              "photoUrls": ["https://minhagata.com/pandorinha.jpg"],
              "category": { "id": 1, "name": "gato" },
              "tags": [{ "id": 1, "name": "fofa" }],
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
    @Story("Cadastrar pet")
    public void deveCadastrarPetSemPhotoUrls() {
        String body = """
            {
              "id": 11111,
              "name": "Pandorinha"
            }
            """;
        given()
                .contentType("application/json")
                .body(body)
                .when()
                .post("/pet")
                .then()
                .statusCode(200);
    }

    @Test(priority = 3)
    @Story("Buscar pet")
    public void deveBuscarPetPorId() {
        given()
                .pathParam("petId", 12345)
                .when()
                .get("/pet/{petId}")
                .then()
                .statusCode(200)
                .body("name", equalTo("Pandorinha"));
    }

    @Test(priority = 4)
    @Story("Buscar pet")
    public void deveRetornar404QuandoPetNaoExiste() {
        given()
                .pathParam("petId", 4444444)
                .when()
                .get("/pet/{petId}")
                .then()
                .statusCode(404);
    }

    @Test(priority = 5)
    @Story("Buscar pet")
    public void deveRetornar404QuandoIdInvalido() {
        given()
                .pathParam("petId", "abc")
                .when()
                .get("/pet/{petId}")
                .then()
                .statusCode(404);
    }

    @Test(priority = 6)
    @Story("Atualizar pet")
    public void deveAtualizarPet() {
        String body = """
            {
              "id": 12345,
              "name": "Pandorinha Atualizada",
              "photoUrls": ["https://minhagata.com/pandorinha.jpg"],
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
                .body("name", equalTo("Pandorinha Atualizada"))
                .body("status", equalTo("pending"));
    }

    @Test(priority = 7)
    @Story("Atualizar pet")
    public void naoDeveAtualizarPetComIdInexistente() {
        String body = """
            {
              "id": 999999999,
              "name": "Pet Fantasma",
              "photoUrls": ["https://foto.com/fantasma.jpg"],
              "status": "available"
            }
            """;
        given()
                .contentType("application/json")
                .body(body)
                .when()
                .put("/pet")
                .then()
                .statusCode(200);
    }

    @Test(priority = 8)
    @Story("Buscar pet por status")
    public void deveBuscarPetPorStatus() {
        given()
                .queryParam("status", "available")
                .when()
                .get("/pet/findByStatus")
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0));
    }

    @Test(priority = 9)
    @Story("Buscar pet por status")
    public void deveRetornar200QuandoStatusInvalido() {
        given()
                .queryParam("status", "invalido")
                .when()
                .get("/pet/findByStatus")
                .then()
                .statusCode(200);
    }

    @Test(priority = 10)
    @Story("Deletar pet")
    public void deveDeletarPet() {
        given()
                .pathParam("petId", 12345)
                .when()
                .delete("/pet/{petId}")
                .then()
                .statusCode(200);
    }

    @Test(priority = 11)
    @Story("Deletar pet")
    public void deveRetornar404AoDeletarPetInexistente() {
        given()
                .pathParam("petId", 444444)
                .when()
                .delete("/pet/{petId}")
                .then()
                .statusCode(404);
    }
}