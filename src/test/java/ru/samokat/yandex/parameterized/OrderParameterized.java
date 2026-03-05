package ru.samokat.yandex.parameterized;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;

import java.util.stream.Stream;

public class OrderParameterized  implements ArgumentsProvider {
    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
        return Stream.of(
                Arguments.of( 1,"Иван", "Иванов", "ул. Пушкина", "1", "+7999999999", "15.04.2026", 1, "black","комментарий1", "Посмотреть статус"),
                Arguments.of(2,"Петр", "Петров", "ул. Маяковского", "2", "+7999999988", "18.04.2026", 2, "grey","комментарий2", "Посмотреть статус")
        );
    }
}
