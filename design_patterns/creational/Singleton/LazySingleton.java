package design_patterns.creational.Singleton;

public class LazySingleton {
    // Holds the single shared instance (initially not created)
    private LazySingleton instance;

    // Private constructor prevents creating objects from outside the class
    private LazySingleton() {}

    LazySingleton getInstance(){
        // Create the instance only when first requested (lazy initialization)
        if(instance == null){
            return new LazySingleton();
        }

        // Return the shared instance
        return instance;
    }
}
/*
1. Lazy Initialization (Not Thread Safe)
This implementation is not thread safe . If multiple threads try to call getInstance() simultaneously when instance is null, it's possible to create multiple instances.
*/