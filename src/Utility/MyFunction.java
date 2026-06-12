package Utility;

public class MyFunction {
    public static void wait(int sn) {
        try {
            Thread.sleep(sn * 2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
