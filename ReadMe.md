# Steps

1. Import Project into IntelliJ `2025.2`
2. Click Generate Sources Button
3. clean [target/classes](services/target/classes) directories
4. Execute [HelloServiceTest](client/src/test/java/de/mcmics/HelloServiceTest.java)

Sample Error:
```
ava.util.MissingResourceException: Can't find bundle for base name Sample, locale fr_FR

	at java.base/java.util.ResourceBundle.throwMissingResourceException(ResourceBundle.java:2059)
	at java.base/java.util.ResourceBundle.getBundleImpl(ResourceBundle.java:1697)
	at java.base/java.util.ResourceBundle.getBundleImpl(ResourceBundle.java:1600)
	at java.base/java.util.ResourceBundle.getBundleImpl(ResourceBundle.java:1555)
	at java.base/java.util.ResourceBundle.getBundle(ResourceBundle.java:935)
	at de.mcmics.HelloService.greet(HelloService.java:14)
	at de.mcmics.HelloServiceTest.greetFrench(HelloServiceTest.java:28)
```

Repeat Steps with `2025.1.4.1` and this works.
