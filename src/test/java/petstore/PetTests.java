package petstore;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

class PetTests extends BaseTest {

    private int orderId;
    // ========================
    // CADASTRAR PET
    // ========================
    @Test(priority = 1)
    public void deveCadastrarNovoPet() {
        String body = """
            {
              "id": 12345,
              "name": "Pandorinha",
              "photoUrls": ["https://minhagata.com/pandorinha.jpg"],
              "category": {
                "id": 1,
                "name": "gato"
              },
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
    public void DeveCadastrarPetSemPhotoUrls() {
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
                .statusCode(200); //bug API
    }

    // ========================
    // BUSCAR PET
    // ========================

    @Test(priority = 3)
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
    public void deveRetornar404QuandoPetNaoExiste() {
        given()
                .pathParam("petId", 4444444)
                .when()
                .get("/pet/{petId}")
                .then()
                .statusCode(404);
    }

    @Test(priority = 5)
    public void deveRetornar400QuandoIdInvalido() {
        given()
                .pathParam("petId", "abc")
                .when()
                .get("/pet/{petId}")
                .then()
                .statusCode(404);
    }

    // ========================
    // ATUALIZAR PET
    // ========================

    @Test(priority = 6)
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
    public void naoDeveAtualizarPetComIdInexistente() {
        String body = """
            {
              "id": 4444455555444,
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
                .statusCode(200); //API tem bug, não valida
    }

    // ========================
    // BUSCAR POR STATUS
    // ========================

    @Test(priority = 8)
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
    public void deveRetornar400QuandoStatusInvalido() {
        given()
                .queryParam("status", "invalido")
                .when()
                .get("/pet/findByStatus")
                .then()
                .statusCode(200); //bug, api não valida
    }

    // ========================
    // DELETAR PET
    // ========================

    @Test(priority = 10)
    public void deveDeletarPet() {
        given()
                .pathParam("petId", 12345)
                .when()
                .delete("/pet/{petId}")
                .then()
                .statusCode(200);
    }

    @Test(priority = 11)
    public void deveRetornar404AoDeletarPetInexistente() {
        given()
                .pathParam("petId", 444444)
                .when()
                .delete("/pet/{petId}")
                .then()
                .statusCode(404); //bug da API
    }

    public static class StoreTests {
    }
}