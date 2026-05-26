import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EmptySource;
import org.junit.jupiter.params.provider.EnumSource;
import provider.PlaceOrderArgumentsProvider;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

    private OrderService orderService = new OrderService();

    @ParameterizedTest
    @DisplayName("Таблица принятия решений:расчет скидки - успешный сценарий")
    @CsvSource({"true,6000,false",
                "false,5500,true",
                "false,5200,false",
                "false,1000,false",
                })
    void calculateDiscountSuccess(boolean isVip, int amount, boolean hasPromo) {

      int result = orderService.calculateDiscount(isVip, amount, hasPromo);
      Assertions.assertEquals(15,result);
      Assertions.assertEquals(10,result);
      Assertions.assertEquals(5,result);

    }

    @ParameterizedTest
    @DisplayName("Таблица принятия решений:скидка не проходит")
    @CsvSource({"false,0,false",
                "false,-6000,true"})

    void calculateDiscountFailed(boolean isVip, int amount, boolean hasPromo) {

      assertThrows(IllegalArgumentException.class, () -> orderService.calculateDiscount(isVip, amount, hasPromo));

    }

    @ParameterizedTest
    @DisplayName("Проверка возможности отмены заказа")
    @EnumSource(names = {"NEW","PAID"})
    void orderCanBeCancelled(OrderStatus status){
        assertTrue(orderService.canBeCancelled(status));
    }

    @ParameterizedTest
    @DisplayName("Проверка возможности отмены заказа")
    @EnumSource(names = {"CANCELED"})
    void orderCannotBeCancelled(OrderStatus status){
        assertFalse(orderService.canBeCancelled(status));
    }

    @ParameterizedTest
    @DisplayName("Проверка размещения заказа")
    @ArgumentsSource(PlaceOrderArgumentsProvider.class)
    void placeOrderCanBeDone(double amount, boolean isBlocked,int itemsCount, boolean expectedResult) {

        boolean result = orderService.canPlaceOrder(amount, isBlocked, itemsCount);
        assertEquals(expectedResult,result);

    }

}