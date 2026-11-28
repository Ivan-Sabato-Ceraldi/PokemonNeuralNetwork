package Pokemon.Utility;

public class MyThread extends Thread{
    private Runnable target;

    public MyThread(Runnable target){
        super(target);
        this.target = target;
    }

    public MyThread(Runnable target, String name){
        super(target, name);
        this.target = target;
    }

    public Runnable getTarget() {
        return target;
    }
}
