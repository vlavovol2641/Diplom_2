import io.qameta.allure.junit4.DisplayName;
import models.User;
import org.junit.Before;
import org.junit.Test;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;

public class UserLoginTest extends BaseUserTest {

    @Before
    public void startup() {
        userSteps.registerUser(user);
    }

    @Test
    @DisplayName("Можно войти под существующим пользователем POST /api/auth/login")
    public void canLoginExistingUser() {
        userSteps.loginUser(user)
                .then()
                .statusCode(200)
                .body("success", is(true))
                .body("accessToken", notNullValue())
                .body("refreshToken", notNullValue())
                .body("user.email", is(user.getEmail()))
                .body("user.name", is(user.getName()));
    }

    @Test
    @DisplayName("Нельзя войти с неверным паролем POST /api/auth/login")
    public void cannotLoginWithWrongPassword() {
        User wrongUser = new User();
        wrongUser.setEmail(user.getEmail());
        wrongUser.setPassword("WrongPassword123");
        userSteps.loginUser(wrongUser)
                .then()
                .statusCode(401)
                .body("success", is(false))
                .body("message", is("email or password are incorrect"));
    }

    @Test
    @DisplayName("Нельзя войти с неверным логином POST /api/auth/login")
    public void cannotLoginWithWrongEmail() {
        User wrongUser = new User();
        wrongUser.setEmail("WrongEmail@yandex.ru");
        wrongUser.setPassword(user.getPassword());
        userSteps.loginUser(wrongUser)
                .then()
                .statusCode(401)
                .body("success", is(false))
                .body("message", is("email or password are incorrect"));
    }
}
