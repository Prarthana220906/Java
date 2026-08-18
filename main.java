class Student {
    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0)
            this.age = age;
        else
            System.out.println("Give a positive integer");
    }

    public void display() {
        System.out.println("Name: " + name + "\nAge: " + age);
    }
}

public class main {
    public static void main(String[] args) {
        Student student1 = new Student("Sakshi", 22);

        System.out.println("Student: " + student1.getName());
        System.out.println("Age: " + student1.getAge());

        student1.setName("Hani");
        student1.setAge(26);

        student1.display();
    }
}