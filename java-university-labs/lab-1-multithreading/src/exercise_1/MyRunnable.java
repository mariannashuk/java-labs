package exercise_1;

public class MyRunnable implements Runnable{
    int idThread;

    public MyRunnable(int nameThread) {
        this.idThread = nameThread;
    }

    @Override
    public void run(){
       try{
            System.out.println("Ракета " + idThread + " на площадке");
            Thread.sleep((int)(Math.random() * (10))+ 1);
            System.out.println("Ракета " + idThread + " осуществляет проверку");
        }
        catch(InterruptedException e)
        {
            System.out.println("Поток " + idThread + " прерван");
        }
        System.out.println("Поток " + idThread + " завершил работу");
    }
}
