public abstract class shape{   //Abstract class
    private String color;
    public shape(String color){   //parameterized constructor
        this.color = color;       //this constructor
    }
    public String getcolor(){    //Encapsulation
        return color;            //getter
    }
    public abstract double calculatearea(); //abstract method
}

public class cirlce extends shape{      //Inheritence
    private double radius;

    public circle(String color, double radius){ //parameterized constructor
        super(color);                           // super constructor
        this.radius = radius;                  // this constructor
    }

    @override                                //Dynamic Polymorphism
    public double calculatearea(){          //method Overriding
        return Math.PI*radius*radius;
    }
}

public class rectangle extends shape{     //Inheritence
    private double width;
    private double height;

    public rectangle(String color, double width, double height){ //Parameterized constructor
        super(color);            //Super constructor
        this.width = width;     //parameterized constructor
        this.height = height;   // This constructor
    }

    @override                        //Polymorphism
    public double calculatearea(){   //method overriding
        return width = height;
    }
}

public class practice{                //main class
    public static void main(String[] args){  //main method

    }
}