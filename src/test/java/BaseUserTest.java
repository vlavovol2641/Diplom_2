import models.User;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.After;
import org.junit.Before;
import steps.UserSteps;

public class BaseUserTest {
    protected final User user = new User();
    protected final UserSteps userSteps = new UserSteps();

    @Before
    public void setup() {
        user.setEmail(RandomStringUtils.randomAlphabetic(8).toLowerCase() + "@yandex.ru");
        user.setPassword(RandomStringUtils.randomAlphanumeric(10));
        user.setName(RandomStringUtils.randomAlphabetic(10));
    }

    @After
    public void teardown() {
        user.saveAccessToken(user);
        if (user.getAccessToken() != null) {
            userSteps.deleteUser(user);
        }
    }
}
