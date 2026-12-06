package design_patterns.creational.Singleton;

public class ThreadSafeSingleton {
    private ThreadSafeSingleton instance;

    private ThreadSafeSingleton() {}

    public synchronized ThreadSafeSingleton getInstance(){

        if(instance == null){
            return new ThreadSafeSingleton();
        }

        return instance;
    }
}


/*

2. Thread safe Singleton

This approach extends lazy initialization by ensuring the Singleton is safe to use in multi-threaded environments

When multiple threads try to access the instance at the same time, synchronization (or locking) ensures that only one thread can create the object, while others wait.

How it works:
- The instance is created only when first requested (lazy initialization).

- The method that returns the instance uses a lock / mutex / synchronization mechanism.

- When a thread enters the protected section, it acquires the lock. Other threads must wait until the lock is released.

- This guarantees that only one instance is created, even under concurrent access..


Performance Consideration

This approach is correct but has a performance cost: every call to getInstance() acquires a lock, even after the instance has been created. Once the instance exists, there is no reason to synchronize. The next approach fixes this.

*/