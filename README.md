# Singleton Design Pattern in Java

This project demonstrates several implementations of the **Singleton Pattern** in Java, ranging from basic thread-safe versions to those handling inheritance and serialization.

---

## Overview

The Singleton Pattern ensures that a class has only one instance and provides a global point of access to it. This project explores:

1. **Double-Checked Locking**: Efficient thread-safe initialization.
2. **Inheritance Issues**: How the pattern behaves with subclasses.
3. **Serialization Safety**: Preventing the creation of new instances during deserialization.

---

## Project Structure

The project is organized into multiple modules, each focusing on a specific aspect of the pattern:

| File | Description |
| --- | --- |
| `Singleton.java` | Standard thread-safe Singleton using `volatile` and double-checked locking. |
| `SingletonSeriazable.java` | An implementation using `readResolve()` to maintain singleton property during serialization. |
| `SingletonInheritance.java` | Demonstrates the complexities of trying to extend a Singleton class. |
| `*Test.java` | Various test suites for performance, multithreading, and instance integrity. |

---

## Key Implementations

### 1. Thread-Safe Singleton (Double-Checked Locking)

Found in `Singleton.java`, this approach minimizes synchronization overhead by checking the instance twice.

```java
public class Singleton {
    private static volatile Singleton instance;

    private Singleton() {}

    public static Singleton getInstance() {
        if (instance == null) {
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
}

```

### 2. Handling Serialization

In `SingletonSeriazable.java`, the `readResolve()` method is implemented. Without this, deserializing a Singleton would create a completely new instance, breaking the pattern.

```java
protected Object readResolve() {
    return getInstance();
}

```

---

## Testing & Validation

The project includes several test classes to ensure the pattern's robustness:

* **`SingletonTest.java`**: Measures performance by timing 1,000,000 calls to `getInstance()`.
* **`SingletonInheritanceTest.java`**:
* **Multithreading**: Uses a `FixedThreadPool` to verify that concurrent access doesn't create multiple instances.
* **Equality**: Ensures `ChildSingleton` and `ParentSingleton` refer to the same instance (though inheritance is generally discouraged for Singletons).


* **`SingletonSerializationTest.java`**: Serializes the object to a file (`singleton.ser`) and compares the deserialized object with the original.

---

## Configuration

The project includes IntelliJ IDEA module files (`.iml`) for easy setup:

* 
`singleton.iml` 


* 
`singletoninheritance.iml` 


* 
`singletonseriazable.iml` 



Each module is configured with a standard source folder at `src/`.

---

## Important Considerations

While Singleton is powerful, it is often considered an "anti-pattern" if overused because:

* It introduces **global state** into an application.
* It makes **Unit Testing** difficult as state persists between tests.
* Inheritance (as shown in `SingletonInheritance.java`) can lead to confusing architectures where the "Single" instance is shared across different types.