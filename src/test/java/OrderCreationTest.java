import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;

import java.util.List;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;

public class OrderCreationTest extends BaseOrderTest {

    @Test
    @DisplayName("Можно создать заказ с авторизацией POST /api/orders")
    public void canCreateOrderWithAuthorization() {
        List<String> ids = orderSteps.getIngredientIds();
        ingredientIds.add(ids.get(0));
        ingredientIds.add(ids.get(1));
        order.setIngredients(ingredientIds);

        orderSteps.createOrder(order, user)
                .then()
                .statusCode(200)
                .body("success", is(true))
                .body("name", notNullValue())
                .body("order.number", notNullValue());
    }

    @Test
    @DisplayName("Можно создать заказ без авторизации POST /api/orders")
    public void canCreateOrderWithoutAuthorization() {
        List<String> ids = orderSteps.getIngredientIds();
        ingredientIds.add(ids.get(0));
        ingredientIds.add(ids.get(1));
        order.setIngredients(ingredientIds);

        orderSteps.createOrder(order)
                .then()
                .statusCode(200)
                .body("success", is(true))
                .body("name", notNullValue())
                .body("order.number", notNullValue());
    }

    @Test
    @DisplayName("Можно создать заказ с ингредиентами POST /api/orders")
    public void canCreateOrderWithIngredients() {
        List<String> ids = orderSteps.getIngredientIds();
        ingredientIds.add(ids.get(0));
        ingredientIds.add(ids.get(1));
        ingredientIds.add(ids.get(2));
        order.setIngredients(ingredientIds);

        orderSteps.createOrder(order, user)
                .then()
                .statusCode(200)
                .body("success", is(true))
                .body("order.ingredients", notNullValue());
    }

    @Test
    @DisplayName("Нельзя создать заказ без ингредиентов POST /api/orders")
    public void cannotCreateOrderWithoutIngredients() {
        orderSteps.createOrder(order, user)
                .then()
                .statusCode(400)
                .body("success", is(false))
                .body("message", is("Ingredient ids must be provided"));
    }

    @Test
    @DisplayName("Нельзя создать заказ с неверным хешем ингредиентов POST /api/orders")
    public void cannotCreateOrderWithWrongIngredientHash() {
        List<String> ids = orderSteps.getIngredientIds();
        ingredientIds.add(ids.get(0) + "invalidHash");
        ingredientIds.add(ids.get(1) + "invalidHash");
        order.setIngredients(ingredientIds);

        orderSteps.createOrder(order, user)
                .then()
                .statusCode(500);
    }
}
