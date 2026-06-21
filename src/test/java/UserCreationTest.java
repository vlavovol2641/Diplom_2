import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;

public class UserCreationTest extends BaseUserTest {

    @Test
    @DisplayName("Можно создать уникального пользователя POST /api/auth/register")
    public void canCreateUniqueUser() {
        userSteps.registerUser(user)
                .then()
                .statusCode(200)
                .body("success", is(true))
                .body("accessToken", notNullValue())
                .body("refreshToken", notNullValue())
                .body("user.email", is(user.getEmail()))
                .body("user.name", is(user.getName()));
    }

    @Test
    @DisplayName("Нельзя создать уже зарегистрированного пользователя POST /api/auth/register")
    public void cannotCreateDuplicateUser() {
        userSteps.registerUser(user);
        userSteps.registerUser(user)
                .then()
                .statusCode(403)
                .body("success", is(false))
                .body("message", is("User already exists"));
    }

    @Test
    @DisplayName("Нельзя создать пользователя без пароля POST /api/auth/register")
    public void cannotCreateUserWithoutPassword() {
        user.setPassword("");
        userSteps.registerUser(user)
                .then()
                .statusCode(403)
                .body("success", is(false))
                .body("message", is("Email, password and name are required fields"));
    }

    @Test
    @DisplayName("Нельзя создать пользователя без почты POST /api/auth/register")
    public void cannotCreateUserWithoutEmail() {
        user.setEmail("");
        userSteps.registerUser(user)
                .then()
                .statusCode(403)
                .body("success", is(false))
                .body("message", is("Email, password and name are required fields"));
    }

    @Test
    @DisplayName("Нельзя создать пользователя без имени POST /api/auth/register")
    public void cannotCreateUserWithoutName() {
        user.setName("");
        userSteps.registerUser(user)
                .then()
                .statusCode(403)
                .body("success", is(false))
                .body("message", is("Email, password and name are required fields"));
    }
}
