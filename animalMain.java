class animal{
    String dog;
    String cat;

    public animal(String dog, String cat){
        this.dog=dog;
        this.cat=cat;
    }

    public void play(){
        System.out.println("Animals love to play");
    }

    public void sound(){
        System.out.println("Animals have a generic sound");
    }
}

class Dog extends animal{
    Dog(String dog){
        super(dog, null);
    }
    @Override
    public void sound(){
        System.out.println("Dog barks");
    }

    @Override
    public void play(){
        System.out.println("Dog loves to play fetch");
    }
}

class Cat extends animal{
    Cat(String cat){
        super(null, cat);
    }
    @Override
    public void sound(){
        System.out.println("Cat meows");
    }

    @Override
    public void play(){
        System.out.println("Cat loves to play with yarn");
    }
}

public class animalMain{
    public static void main (String[] args){
        Dog dog1 = new Dog("Husky");
        Cat cat1 = new Cat("British Shorthair");
        dog1.sound();
        cat1.sound();
        dog1.play();
        cat1.play();

    }
}