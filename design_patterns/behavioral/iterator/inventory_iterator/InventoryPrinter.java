package design_patterns.behavioral.iterator.inventory_iterator;

public class InventoryPrinter {

    void printStore(MyIterator<Integer> iterator){
        while(iterator.hasNext()){
            System.out.println(iterator.next());
        }
    }
    public static void main(String[] args) {
        StoreA storeA = new StoreA();


        InventoryPrinter printer = new InventoryPrinter();
        printer.printStore(storeA.getIterator());
    }

}
