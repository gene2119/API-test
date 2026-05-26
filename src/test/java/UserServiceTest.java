import org.junit.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;


public class UserServiceTest {

    private  UserService userService = new UserService();

    @Test
    @DisplayName("Проверка пограничных значений")
    public void userServiceTestCheck(){

        Assertions.assertFalse( userService.isValidAge(17));
        Assertions.assertTrue( userService.isValidAge(18));
        Assertions.assertTrue( userService.isValidAge(19));
        Assertions.assertTrue( userService.isValidAge(59));
        Assertions.assertTrue( userService.isValidAge(60));
        Assertions.assertFalse( userService.isValidAge(61));
    }

    @ParameterizedTest
    @DisplayName("Проверка пограничных значений через CSV File")
    @CsvFileSource(resources = "/Agedata.csv",numLinesToSkip = 1)
    public void userServiceTestCheck2(int age,boolean expected){

      Assertions.assertEquals(expected,userService.isValidAge(age));

    }

    @DisplayName("Проверка эквивалентных значений")
    @ParameterizedTest
    @ValueSource(strings = {"rtyue","jghfndyensodbfirjgnfydtsreac"})
    void isValidPassword(String password) {

        Assertions.assertFalse(userService.isValidPassword(password));

    }

    @ParameterizedTest
    @ValueSource(ints = {0,999,1000,4999,5000,5001})
    @DisplayName("Проверка скидки")
    void calculateDiscount(int discount) {

        Assertions.assertEquals(0,userService.calculateDiscount(0));
        Assertions.assertEquals(0,userService.calculateDiscount(999));
        Assertions.assertEquals(5,userService.calculateDiscount(1000));
        Assertions.assertEquals(5,userService.calculateDiscount(4999));
        Assertions.assertEquals(5,userService.calculateDiscount(5000));
        Assertions.assertEquals(10,userService.calculateDiscount(5001));


    }

    @ParameterizedTest
    @CsvSource({"fake12348@mail.ru,25487910"})
    @DisplayName("Проверка ввода пароля")
    void register1(String email,String password) {

        Assertions.assertTrue(userService.register(email, password));

    }

    @ParameterizedTest
    @CsvSource({ "fake155.mail.ru,12345678",
                 "fake@mail.ru,1234",
                 "fake,879.mail.ru,3254"})
    @DisplayName("Проверка ввода пароля")
    void register2(String email,String password) {

        Assertions.assertFalse(userService.register(email, password));

    }
}