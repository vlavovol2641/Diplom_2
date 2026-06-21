import models.Order;
import models.User;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.After;
import org.junit.Before;
import steps.OrderSteps;
import steps.UserSteps;

import java.util.ArrayList;
import java.util.List;

public class BaseOrderTest {
    protected final User user = new User();
    protected final Order order = new Order();
    protected final UserSteps userSteps = new UserSteps();
    protected final OrderSteps orderSteps = new OrderSteps();
    protected List<String> ingredientIds = new ArrayList<>();

    @Before
    public void setup() {
        user.setEmail(RandomStringUtils.randomAlphabetic(8).toLowerCase() + "@yandex.ru");
        user.setPassword(RandomStringUtils.randomAlphanumeric(10));
        user.setName(RandomStringUtils.randomAlphabetic(10));
        userSteps.registerUser(user);
        user.saveAccessToken(user);
        order.setIngredients(ingredientIds);
    }

    @After
    public void teardown() {
        if (user.getAccessToken() != null) {
            userSteps.deleteUser(user);
        }
    }
}
