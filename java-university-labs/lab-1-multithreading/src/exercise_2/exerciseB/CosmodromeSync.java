package exercise_2.exerciseB;

import exercise_2.cosmodrome.ICosmodrome;

import java.util.HashSet;

public class CosmodromeSync implements ICosmodrome {

    private int freeStartingAreasCount;
    private HashSet<String> freeStartingAreas;

    public CosmodromeSync(HashSet<String> freeStartingAreas) {
        this.freeStartingAreas = new HashSet<>(freeStartingAreas);
        this.freeStartingAreasCount = this.freeStartingAreas.size();
    }

    public synchronized  int getFreeStartingAreasCount() {
        return freeStartingAreasCount;
    }
    public synchronized  void setFreeStartingAreasCount(int freeStartingAreasCount) {
        this.freeStartingAreasCount = freeStartingAreasCount;
    }

    public synchronized HashSet<String> getFreeStartingAreas() {
        return freeStartingAreas;
    }
    public void setFreeStartingAreas(HashSet<String> freeStartingAreas) {
        this.freeStartingAreas = freeStartingAreas;
    }

    public synchronized int remove()
    {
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
        return -1;
    }
    public synchronized void add(int integer)
    {
        int count = freeStartingAreasCount;
        freeStartingAreas.add("Площадка " + integer);
        freeStartingAreasCount =++count;
    }
}
