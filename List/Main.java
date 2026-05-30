
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // List is the main collection class from which the Array List is Extended
        // Here are the operation on the Array List
        // It is ordered and can contains duplicate data
        // Declartion of the elements
        // ArrayList<Integer> arrayList = new ArrayList<>();

        // // addition of elements
        // arrayList.add(10);
        // arrayList.add(20);
        // arrayList.add(40);

        // // To get the total size of the element
        // System.out.println(arrayList.size());

        // // To get the value at a index
        // System.out.println(arrayList.get(2));

        // // for each loop to itearte in list
        // for(int i:arrayList){
        //     System.out.println(i);
        // }

        // // To verify the existence
        // System.out.println(arrayList.contains(10));
        // System.out.println(arrayList.contains(30));

        // // To add an element at a index
        // arrayList.add(2, 50);

        // // To replace any item at any index
        // arrayList.set(1, 15);

        // To declare initial capacity of an ArrayList
        ArrayList<Integer> list = new ArrayList<>(11);

        // Cheaking its size and its elemnets
        System.out.println(list.size());
        System.out.println(list.get(1));
    }
}