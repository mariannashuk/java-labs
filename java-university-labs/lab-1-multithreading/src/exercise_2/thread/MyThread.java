package exercise_2.thread;

import exercise_2.cosmodrome.ICosmodrome;

import java.util.HashSet;

public class MyThread extends Thread{
   public ICosmodrome cosmodrome;
   public String name;

    public MyThread(ICosmodrome cosmodrome,String name) {
        this.cosmodrome = cosmodrome;
        this.name = name;
    }

    /*ЭТО ПОПЫТКИ ОБЪЕДИНИТЬ СООБЩЕНИЯ И ЗАДАНИЯ В ОДНОМ МЕТОДЕ
    public int remove()

    { */
        /*System.out.println(name + " пытается попасть на любую свободную площадку ");
        int check = cosmodrome.remove();
        if(check!=-1)
        {
            System.out.println(name + " на площадке " + check + "\nКоличество свободных площадок = " + cosmodrome.getFreeStartingAreasCount());
            return true;}
        else{
            System.out.println("КОНФЛИКТ! " + name + " пытается попасть на любую свободную площадку, но она уже занята"+
                    "\nКоличество свободных площадок = " + cosmodrome.getFreeStartingAreasCount());
            return false;}

        System.out.println(name + " пытается попасть на любую свободную площадку ");
        int count = cosmodrome.getFreeStartingAreasCount();
        boolean check = false;
        Thread.yield();
        if(count>0)
        {
            for(int i = 1;i<=count;i++)
            {
                if(check = cosmodrome.getFreeStartingAreas().remove("Площадка " + i))
                {
                    if(check)
                    {
                        cosmodrome.setFreeStartingAreasCount(--count);
                        System.out.println(name + " на площадке " + i + "\nКоличество свободных площадок = " + cosmodrome.getFreeStartingAreasCount());
                        return i;}
                }
            }
            System.out.println("КОНФЛИКТ! " + name + " пытается попасть на любую свободную площадку, а таких нет"+
                    "\nКоличество свободных площадок = " + cosmodrome.getFreeStartingAreasCount());
        }
        return -1;
    }
    public void add(int integer)
    {
        int count = cosmodrome.getFreeStartingAreasCount();
        Thread.yield();
        cosmodrome.getFreeStartingAreas().add("Площадка " + integer);
        cosmodrome.setFreeStartingAreasCount(++count);
        System.out.println(name + " освободила площадку " + integer + "\nКоличество свободных площадок = " + cosmodrome.getFreeStartingAreasCount());
    }

    @Override
    public void run()
    {
        if(cosmodrome instanceof CosmodromeSync)
        {
            synchronized (MyThread.class){ int c = remove();
            if(c != -1){add(c);}
        }
        if(cosmodrome instanceof CosmodromeLock)
        {
            int c = remove();
            if(c != -1){add(c);}
        }

          int c = remove();
          if(c != -1){add(c);}
    }*/

    public int remove()
    {
        System.out.println(name + " пытается попасть на любую свободную площадку ");
        int check = cosmodrome.remove();
        if(check!=-1)
        {
            System.out.println(name + " на площадке " + check + "\nКоличество свободных площадок = " + cosmodrome.getFreeStartingAreasCount());
            return check;}
        else{
            System.out.println("КОНФЛИКТ! " + name + " пытается попасть на любую свободную площадку, но они все заняты"+
                    "\nКоличество свободных площадок = " + cosmodrome.getFreeStartingAreasCount());
            return -1;}
    }
    public void add(int place)
    {
        cosmodrome.add(place);
        System.out.println("Ракета " + name + " освободила площадку " + place + "\nКоличество свободных площадок = " + cosmodrome.getFreeStartingAreasCount());
    }

    @Override
    public void run()
    {
        int c = remove();
        if(c != -1){add(c);}
    }
    public static void runExperiment(ICosmodrome cosmodrome) throws Exception
    {
        int i = 5;
        HashSet<Thread> array = new HashSet<>(i);
        for(int j = 0;j<i;j++)
        {
            array.add(new MyThread(cosmodrome, "Ракета " + (j+1)));
        }
        for(Thread t : array){t.start();}
        for(Thread t : array){t.join();}
        System.out.println("\nКоличество свободных площадок = " + cosmodrome.getFreeStartingAreasCount() +
                " (ожидалось 3)");

    }
}
