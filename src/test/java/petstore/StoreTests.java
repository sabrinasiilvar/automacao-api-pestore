package petstore;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
@Epic("Petstore API")
@Feature("Store")
public class StoreTests extends BaseTest {

    private int orderId;

    // ========================
    // INVENTÁRIO
    // ========================

    @Test(priority = 1)
    public void deveBuscarInventario() {
        given()
                .when()
                .get("/store/inventory")
                .then()
                .statusCode(200)
                .body("available", notNullValue());
    }

    // ========================
    // PEDIDO
    // ========================

    @Test(priority = 2)
    public void deveCriarPedido() {
        String body = """
            {
              "id": 1,
              "petId": 12345,
              "quantity": 1,
              "status": "placed",
              "complete": true
            }
            """;

        Response response = given()
                .contentType("application/json")
                .body(body)
                .when()
                .post("/store/order");

        response.then()
                .statusCode(200)
                .body("status", equalTo("placed"));

        orderId = response.jsonPath().getInt("id");
        System.out.println("Order ID extraído: " + orderId);
    }

    @Test(priority = 3)
    public void deveBuscarPedidoPorId() {
        given()
                .pathParam("orderId", orderId)
                .when()
                .get("/store/order/{orderId}")
                .then()
                .statusCode(200)
                .body("id", equalTo(orderId))
                .body("status", equalTo("placed"));
    }

    @Test(priority = 4)
    public void deveRetornar404PedidoInexistente() {
        given()
                .pathParam("orderId", 999999)
                .when()
                .get("/store/order/{orderId}")
                .then()
                .statusCode(404);
    }

    @Test(priority = 5)
    public void deveDeletarPedido() {
        given()
                .pathParam("orderId", orderId)
                .when()
                .delete("/store/order/{orderId}")
                .then()
                .statusCode(200);
    }
}