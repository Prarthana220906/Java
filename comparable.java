import java.util.HashMap;
import java.util.Map;

class student{
    String name;
    int mark;
    student(String name, int mark){
        this.name=name;
        this.mark=mark;
    }

    class marks implements Comparable<marks>{
        int  mark;
        @Override
        public int compareTo(marks o){
            return 0;
        }
    }
    
}

@Override
public String toString(){
    return super.toString();

}

public static void main(String[] args){
    Map<String,Integer> map = new HashMap<>();
    map.put("Siya",85);
    map.put("Nikitha",92);
    map.put("Prarthana",78);
    map.put("Nisha",90);
    System.out.println("Student Marks: "+ map);

    StringBuffer marks = new StringBuffer();
    marks.append("marks: 75");
    System.out.println("Student Marks: "+ marks);
}



