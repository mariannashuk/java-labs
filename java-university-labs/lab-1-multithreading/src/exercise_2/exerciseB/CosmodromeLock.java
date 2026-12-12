package exercise_2.exerciseB;

import exercise_2.cosmodrome.ICosmodrome;

import java.util.HashSet;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class CosmodromeLock implements ICosmodrome {

    private int freeStartingAreasCount;
    private HashSet<String> freeStartingAreas;
    private Lock lock = new ReentrantLock();

    public CosmodromeLock(HashSet<String> freeStartingAreas) {
        this.freeStartingAreas = new HashSet<>(freeStartingAreas);
        this.freeStartingAreasCount = this.freeStartingAreas.size();
    }

    public int getFreeStartingAreasCount() {
        try{lock.lock(); return freeStartingAreasCount;}
        finally{ lock.unlock();}
    }
    public void setFreeStartingAreasCount(int freeStartingAreasCount) {
        try{lock.lock(); this.freeStartingAreasCount = freeStartingAreasCount;}
        finally{ lock.unlock();}
    }

    public HashSet<String> getFreeStartingAreas() {
        try{lock.lock(); return freeStartingAreas;}
        finally{ lock.unlock();}
    }
    public void setFreeStartingAreas(HashSet<String> freeStartingAreas) {
       this.freeStartingAreas = freeStartingAreas;
    }

    public int remove()
    {
        try{
            lock.lock();
        int count = freeStartingAreasCount;
        if(count>0)
        {
            for(int i = 1;i<=3;i++)
            {
                if(freeStartingAreas.remove("Площадка " + i))
                {
                    freeStartingAreasCount =--count;
                    return i;
                }
            }
        }
        return -1;}
        finally{ lock.unlock();}
    }
    public void add(int integer)
    {
        try{
        lock.lock();
        int count = freeStartingAreasCount;
        freeStartingAreas.add("Площадка " + integer);
        freeStartingAreasCount =++count;}
        finally{ lock.unlock();}
    }
}
