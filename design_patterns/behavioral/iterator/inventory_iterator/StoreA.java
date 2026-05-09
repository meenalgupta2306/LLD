package design_patterns.behavioral.iterator.inventory_iterator;

import java.util.ArrayList;
import java.util.List;

public class StoreA {
    private List<Integer> items = new ArrayList<>();

    public MyIterator<Integer> getIterator(){
        return new Iterator(items);
    }
}


class Iterator implements MyIterator<Integer>{
    private List<Integer> items;
    int currentIndex=0;

    Iterator(List<Integer> items){
        this.items=items;
    }
    @Override
    public boolean hasNext(){
        return currentIndex < items.size();
    }

    @Override
    public Integer next(){
        if(!hasNext()){
            throw new RuntimeException("No more items");
        }
        return items.get(currentIndex++);
    }
}