package de.mcmics;

import org.junit.jupiter.api.Assertions;

import java.util.Locale;

class HelloServiceTest {

    private final HelloService helloService = new HelloService();

    @org.junit.jupiter.api.BeforeAll
    static void setUpDefaultLocale() {
        Locale.setDefault(Locale.US);
    }

    @org.junit.jupiter.api.Test
    void greetGermany() {
        Assertions.assertEquals("Hallo", helloService.greet(() -> Locale.GERMANY));
    }

    @org.junit.jupiter.api.Test
    void greetUs() {
        Assertions.assertEquals("Hello", helloService.greet(() -> Locale.US));
    }

    @org.junit.jupiter.api.Test
    void greetFrench() {
        Assertions.assertEquals("Hello", helloService.greet(() -> Locale.FRANCE));
    }
}