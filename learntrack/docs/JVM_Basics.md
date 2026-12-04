# JVM basics

The JDK (Java Development Kit) provides tools for developing Java programs,
including the `javac` compiler. The JRE (Java Runtime Environment) provides
what is needed to run Java programs, including the JVM (Java Virtual Machine).
The JVM executes Java bytecode rather than Java source code directly.

Bytecode is the platform-independent instruction format produced by compiling
Java source into `.class` files. "Write once, run anywhere" means that the
same compatible bytecode can run on different operating systems when each has
a suitable JVM, without recompiling the source for each system.
