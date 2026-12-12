package exercise_2.cosmodrome;

import java.util.HashSet;

public class Cosmodrome implements ICosmodrome {

    private int freeStartingAreasCount;
    private HashSet<String> freeStartingAreas;

    public Cosmodrome(HashSet<String> freeStartingAreas) {
        this.freeStartingAreas = new HashSet<>(freeStartingAreas);
        this.freeStartingAreasCount = this.freeStartingAreas.size();
    }

    public int getFreeStartingAreasCount() {
        return freeStartingAreasCount;
    }
    public void setFreeStartingAreasCount(int freeStartingAreasCount) {
        this.freeStartingAreasCount = freeStartingAreasCount;
    }

    public HashSet<String> getFreeStartingAreas() {
        return freeStartingAreas;
    }
    public void setFreeStartingAreas(HashSet<String> freeStartingAreas) {
        this.freeStartingAreas = freeStartingAreas;
    }

    public int remove()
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
    public void add(int integer)
    {
        int count = freeStartingAreasCount;
        freeStartingAreas.add("Площадка " + integer);
        freeStartingAreasCount =++count;
    }
}
