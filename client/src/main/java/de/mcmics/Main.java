package de.mcmics;

import java.util.Locale;
import java.util.logging.Logger;
import java.util.stream.Stream;

public class Main {
    private static final Logger log = Logger.getLogger(Main.class.getName());
    private static final HelloService helloService = new HelloService();

    public static void main(String[] args) {
    Locale.setDefault(Locale.US);
        final var helloService = new HelloService();

        Stream.of(Locale.US, Locale.GERMANY, Locale.ENGLISH, Locale.FRANCE)
                .forEach(Main::sayHello);
    }

    private static void sayHello(Locale locale) {
        log.info(helloService.greet(() -> locale));
    }
}