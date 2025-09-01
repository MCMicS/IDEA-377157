package de.mcmics;

import java.util.Locale;
import java.util.ResourceBundle;
import java.util.function.Supplier;

public class HelloService {

    public String greet() {
        return greet(Locale::getDefault);
    }

    public String greet(Supplier<Locale> localeProvider) {
        return ResourceBundle.getBundle("Sample", localeProvider.get())
                .getString("greeting");
    }
}
