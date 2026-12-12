package exercise_2.exerciseB;

import exercise_2.cosmodrome.ICosmodrome;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

public class CosmodromeAtomic implements ICosmodrome {

    private AtomicInteger freeStartingAreasCount;
    private Set<String> freeStartingAreas;

    public CosmodromeAtomic(Set<String> freeStartingAreas) {
        this.freeStartingAreas = Collections.synchronizedSet(new HashSet<>(freeStartingAreas));
        this.freeStartingAreasCount = new AtomicInteger(this.freeStartingAreas.size());
    }

    public int getFreeStartingAreasCount() {
        return freeStartingAreasCount.get();
    }
    public void setFreeStartingAreasCount(int freeStartingAreasCount) {
        this.freeStartingAreasCount.set(freeStartingAreasCount);
    }

    public Set<String> getFreeStartingAreas() {
        return freeStartingAreas;
    }
    public void setFreeStartingAreas(HashSet<String> freeStartingAreas) {
        this.freeStartingAreas = freeStartingAreas;
    }

    public int remove()
    {
        for(int i = 1; i <= 3; i++)
        {
            if(freeStartingAreas.remove("Площадка " + i))
            {
                freeStartingAreasCount.decrementAndGet();
                return i;
            }
        }
        return -1;
    }

    public void add(int integer)
    {
        if(freeStartingAreas.add("Площадка " + integer))
        {
            freeStartingAreasCount.incrementAndGet();
        }
    }


}
