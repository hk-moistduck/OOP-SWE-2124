public class Dog {
    
    private String name;
    private int age;
    private String breed;

    public Dog(String name, int age, String breed){
        this.name = name;
        this.age = age;
        this.breed = breed;
    }

    public void bark(){
        System.out.println(name + " says woof woof");
    }

    public void spin(){
        System.out.println(name + " is spinning");
    }

    public void run(){
        System.out.println(name + " is running");
    }

    public static void main(String[] args) {
        Dog dog = new Dog("samya", 67, "pitbull");
        dog.bark();
        dog.spin();
        dog.run();
    }
}
