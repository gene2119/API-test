import com.sun.source.tree.AssertTree;
import org.junit.Assert;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class OrderFilterServiceTest {

    private OrderFilterService orderFilterService = new OrderFilterService();

    static Stream<Arguments> filterData() {
        return Stream.of(
                Arguments.of("New","Courier","Regular"),
                Arguments.of("Paid","Courier","Regular"),
                Arguments.of("Cancelled","Courier","Regular"),
                Arguments.of("New","PickUp","VIP"),
                Arguments.of("Paid","PickUp","VIP"),
                Arguments.of("Cancelled","PickUp","VIP")

        );
    }


    @ParameterizedTest
    @DisplayName("Попарное тестирование статуса заказа")
    @MethodSource("filterData")
    void testFilterOrders(String status, String deliveryType,
                          String userType) {

        assertTrue(orderFilterService.filterOrders(status,deliveryType,
                userType));

    }


}