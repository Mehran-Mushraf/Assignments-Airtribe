# Java setup

The project was compiled with JDK 11 (javac 11.0.27). Install a JDK 11 or
later, configure `JAVA_HOME` if needed, and add its `bin` directory to `PATH`.
Check the installation in a terminal:

```powershell
java -version
javac -version
```

To try a Hello World program, save the following as `HelloWorld.java`:

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello World");
    }
}
```

Run `javac HelloWorld.java` to compile it and `java HelloWorld` to execute it.
The program prints `Hello World`. See the README for LearnTrack commands.
