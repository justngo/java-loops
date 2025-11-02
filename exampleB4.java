
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

// For, enhanced for, while, forEach, do_while,
public class exampleB4 {

    public static void main(String[] args) {
        ArrayList<String> a = new ArrayList<>();
        HashMap<Integer, Double> b = new HashMap<>();

        a.add("Justin");
        a.add("bruh");
        a.add("hi");
        b.put(5, 8.0);
        b.put(3, 8.0);

        //for
        System.out.println("Conventional for loop");

        for (int i = 0; i < a.size(); i++) {
            System.out.println(a.get(i));
        }

        Iterator<Entry<Integer, Double>> iterator = b.entrySet().iterator();
        for (int i = 0; i < b.size(); i++) {
            Entry<Integer, Double> e = iterator.next();
            System.out.println(e.getKey() + " " + e.getValue());
        }

        //enhanced for
        System.out.println("------------");
        System.out.println("Enhanced for loop");

        for (String s : a) {
            System.out.println(s);
        }

        for (Entry<Integer, Double> e : b.entrySet()) {
            System.out.println(e.getKey() + " " + e.getValue());
        }

        //while
        System.out.println("------------");
        System.out.println("while loop");

        Iterator<String> itr = a.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        Iterator<Entry<Integer, Double>> iterator2 = b.entrySet().iterator();
        while (iterator2.hasNext()) {
            System.out.println(iterator2.next());
        }

        //for each [Lambda expression]
        System.out.println("------------");
        System.out.println("for each loop");

        a.forEach(action -> {
            System.out.println(action);
        });

        b.forEach((k, v) -> {
            System.out.println(k + " " + v);
        });

        //do while
        System.out.println("------------");
        System.out.println("do while loop");

        Iterator<String> itr3 = a.iterator();
        do {
            System.out.println(itr3.next());
        } while (itr3.hasNext());      
        
        Iterator<Entry<Integer, Double>> itr4 = b.entrySet().iterator();
        do {
            System.out.println(itr4.next());
        } while (itr4.hasNext());
        
    }
}
