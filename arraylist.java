import java.util.ArrayList;
import java.util.List;

public class arraylist{
    public static void main(String[] args){
        //Syntax for list
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(2);
        list.add(3);
        System.out.println(list);
        List<String> list1 = new ArrayList<>();
        list1.add("Siya");
        list1.add("Nikitha");
        list1.add("Prarthana");
        list1.add("Nisha");

        System.out.println("List of students: "+ list1);

        System.out.println("Access the index element: "+ list1.get(2));
        list1.set(2,"Nisha");
        System.out.println("List of students after modification: "+ list1);
        list1.remove("Siya");
        System.out.println("List of students after removing: "+ list1);
        list1.set(2,"Prarthana");
        System.out.println("List of students after modification: "+ list1);
        System.out.println("Size of the element: "+ list1.size());
        for(String s: list1){
            System.out.println(s);
        }
        list.clear();
        System.out.println("Size of the element: "+ list1.isEmpty());
    }
}