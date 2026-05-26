package provider;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;

import java.util.stream.Stream;

public class PlaceOrderArgumentsProvider implements ArgumentsProvider {

    @Override
    public Stream<?extends Arguments> provideArguments(ExtensionContext context) throws Exception {

        return Stream.of(
                Arguments.of(499, false, 2,false),
                Arguments.of(500, false, 2,true),
                Arguments.of(501, false, 2,true),
                Arguments.of(-1, false, 2,false),
                Arguments.of(0, false, 2,false),
                Arguments.of(600, true, 2,false),
                Arguments.of(600, false, -1,false),
                Arguments.of(600, false, 0, false),
                Arguments.of(600, false, 1,true));

    }
}
