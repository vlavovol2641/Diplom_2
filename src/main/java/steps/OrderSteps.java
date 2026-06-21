package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import models.Order;
import models.User;

import java.util.List;

import static config.RestConfig.MAIN_URI;
import static io.restassured.RestAssured.given;

public class OrderSteps {
    private static final String INGREDIENTS_HANDLER = "/api/ingredients";
    private static final String ORDERS_HANDLER = "/api/orders";

    @Step("Получение списка ингредиентов")
    public List<String> getIngredientIds() {
        return given()
                .baseUri(MAIN_URI)
                .when()
                .get(INGREDIENTS_HANDLER)
                .then()
                .extract()
                .path("data._id");
    }

    @Step("Создание заказа без авторизации")
    public Response createOrder(Order order) {
        return given()
                .baseUri(MAIN_URI)
                .contentType(ContentType.JSON)
                .body(order)
                .when()
                .post(ORDERS_HANDLER);
    }

    @Step("Создание заказа с авторизацией")
    public Response createOrder(Order order, User user) {
        return given()
                .baseUri(MAIN_URI)
                .contentType(ContentType.JSON)
                .header("Authorization", user.getAccessToken())
                .body(order)
                .when()
                .post(ORDERS_HANDLER);
    }
}
