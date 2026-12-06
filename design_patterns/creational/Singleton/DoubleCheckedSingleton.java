package design_patterns.creational.Singleton;

public class DoubleCheckedSingleton {
    private volatile DoubleCheckedSingleton instance;

    private DoubleCheckedSingleton() {

    }

    public DoubleCheckedSingleton getInstance(){

        if(instance == null){
            synchronized(this){
                if(instance == null){
                    return new DoubleCheckedSingleton();
                }
            }
        }

        return instance;
    }
}

/*
Double-checked locking reduces the performance overhead by only synchronizing during the first object creation. After the instance exists, threads skip the lock entirely.

1. If the first check passes, we synchronize/lock and check the same condition one more time because multiple threads may have passed the first check.
2. The instance is created only if both checks pass.

*/
