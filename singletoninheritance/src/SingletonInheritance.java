public class SingletonInheritance {
    private static SingletonInheritance instance;

    protected SingletonInheritance() {
    }

    public static SingletonInheritance getInstance() {
        if (instance == null) {
            synchronized (SingletonInheritance.class) {
                if (instance == null) {
                    instance = new SingletonInheritance();
                }
            }
        }
        return instance;
    }

    public void showMessage() {
        System.out.println("Singleton Instance: " + this);
    }
}

class ChildSingleton extends SingletonInheritance {
    private ChildSingleton() {
        super();
    }

    public static SingletonInheritance getInstance() {
        return SingletonInheritance.getInstance();
    }
}
