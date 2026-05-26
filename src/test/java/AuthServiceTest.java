
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import provider.LoginArgumentsProvider;

import static org.junit.Assert.*;

class AuthServiceTest {

    AuthService authService = new AuthService();

    @ParameterizedTest
    @DisplayName("Проверяет наличие нуля в названии почты")
    @NullSource
    void testIsNullInEmail(String email) {
        assertFalse(authService.isValidEmail(email));
    }


    @ParameterizedTest
    @DisplayName("Проверяет пустое значение в поле почты")
    @EmptySource
    void testIsEmptyEmail(String email){
        assertFalse(authService.isValidEmail(email));
    }

    @ParameterizedTest
    @DisplayName("Проверяет наличие нуля в названии почты и пустое значение в поле почты")
    @NullAndEmptySource
    @ValueSource(strings = {"heroemail.ru", "Fioanamail"})
    void testIsNullInEmailAndEmptyEmail(String email) {
        assertFalse(authService.isValidEmail(email));
    }

    @ParameterizedTest
    @DisplayName("Проверка негативного сценария")
    @ValueSource(strings ="@mail.ru")
    void testIsValidEmail2(String email) {
        assertFalse(authService.isValidEmail2(email));
    }

    @ParameterizedTest
    @DisplayName("Проверка с ArgumentsSource")
    @ArgumentsSource(LoginArgumentsProvider.class)
    void testIsValidEmail3(String email, String password, boolean expectedResult) {
        assertEquals(expectedResult, authService.login(email, password));
    }

    @ParameterizedTest
    @DisplayName("Проверка негативного сценария регистрации Username")
    @NullAndEmptySource
    @ValueSource(strings = {"Gr","nbvgyhtre","asdfghjkloi", "gfyntbs M"})
    void testValidUsername(String username) {
        assertFalse(authService.isValidUsername(username));
    }

}

