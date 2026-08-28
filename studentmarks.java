import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class studentmarks {
    public static void main(String[]args){
        List<Integer>marks = new ArrayList<>();
        marks.add(85);
        marks.add(92);
        marks.add(78);
        marks.add(90);
        marks.add(65);
        marks.add(88);
        marks.add(76);
        System.out.println("List of marks: "+ marks);
        int highest = Collections.max(marks);
        int lowest = Collections.min(marks);
        System.out.println("Highest mark: "+ highest);
        System.out.println("Lowest mark: "+ lowest);
    

    }

    
}
