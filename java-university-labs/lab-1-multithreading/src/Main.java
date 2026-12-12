import exercise_1.MyRunnable;
import exercise_2.cosmodrome.Cosmodrome;
import exercise_2.exerciseB.CosmodromeAtomic;
import exercise_2.exerciseB.CosmodromeLock;
import exercise_2.exerciseB.CosmodromeSync;
import exercise_2.thread.MyThread;

import java.util.HashSet;

public class Main {
    public static void main(String[] args) throws InterruptedException{

        System.out.println("ЗАДАНИЕ 1 | ВАРИАНТ 29");
        Thread t1 = new Thread(new MyRunnable(1));
        Thread t2 = new Thread(new MyRunnable(2));
        Thread t3 = new Thread(new MyRunnable(3));
        Thread t4 = new Thread(new MyRunnable(4));
        Thread t5 = new Thread(new MyRunnable(5));
        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();

        t1.join();
        t2.join();
        t3.join();
        t4.join();
        t5.join();

        System.out.println("\n\nЗАДАНИЕ 2 ЧАСТЬ А | ВАРИАНТ 29");

        HashSet<String> array = new HashSet<String>();
        array.add("Площадка 1");
        array.add("Площадка 2");
        array.add("Площадка 3");

        Cosmodrome cosmodrome = new Cosmodrome(array);
        try{ MyThread.runExperiment(cosmodrome);}
        catch(Exception e) {throw new RuntimeException(e);}


        System.out.println("\n\nЗАДАНИЕ 2 ЧАСТЬ Б SYNCHRONIZED | ВАРИАНТ 29");
        CosmodromeSync cosmodromeSync = new CosmodromeSync(array);
        try{ MyThread.runExperiment(cosmodromeSync);}
        catch(Exception e) {throw new RuntimeException(e);}

        System.out.println("\n\nЗАДАНИЕ 2 ЧАСТЬ Б LOCK | ВАРИАНТ 29");
        CosmodromeLock cosmodromeLock = new CosmodromeLock(array);

        try{ MyThread.runExperiment(cosmodromeLock);}
        catch(Exception e) {throw new RuntimeException(e);}

        System.out.println("\n\nЗАДАНИЕ 2 ЧАСТЬ Б АТОМАРНЫЕ КЛАССЫ | ВАРИАНТ 29");
        CosmodromeAtomic cosmodromeAtomic = new CosmodromeAtomic(array);

        try{ MyThread.runExperiment(cosmodromeAtomic);}
        catch(Exception e) {throw new RuntimeException(e);}

    }
}