package provider;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;

import java.util.stream.Stream;

public class LoginArgumentsProvider implements ArgumentsProvider {


    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext context) throws Exception {
        return Stream.of
                (       Arguments.of("test@test.com", "password123", true),
                        Arguments.of("testtest@test.com", "password23526", true),
                        Arguments.of("test.com", "password123", false));
    }
}
