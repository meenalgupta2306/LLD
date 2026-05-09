package design_patterns.behavioral.iterator.inventory;
import java.util.*;
public class InventoryPrinter {

    public static void main(String[] args) {
        StoreA storeA = new StoreA();
        StoreB storeB = new StoreB();
        
        List<Integer> inventory = storeA.getItems();

        for(Integer item : inventory){
            System.out.println(item);
        }

        int[] inventoryB = storeB.getItems();
        for(Integer item : inventoryB){
            System.out.println(item);
        }
        
    }

}
