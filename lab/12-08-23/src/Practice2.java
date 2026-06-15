class Animal {
    private String name;
    private int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }
//    String

    public int getAge() {
        return age;
    }
    //Alexis a Albatross, aged 39
    void print(){
        System.out.print(getName()+" a "+getClass().getSimpleName()+", aged "+getAge());
    }
    boolean isLethalToAdultHumans(){
        return false;
    }
// your code
}
class Bird extends Animal{
    Bird(String Name, int age){
        super(Name,age);
    }
}
class Albatross extends Bird{
    Albatross(String Name,int age){
        super(Name,age);
    }
}

class Mammal extends Animal{
    Mammal(String Name, int age){
        super(Name,age);
    }
    void printBloodType(){
        System.out.print(", Warm-Blooded!");
    }
}
class Dog extends Mammal{
    public Dog(String Name, int age) {
        super(Name, age);
    }

}
class FruitBat extends Mammal{
    public FruitBat(String Name, int age) {
        super(Name, age);
    }
}
class Platypus extends Mammal{
    public Platypus(String Name, int age) {
        super(Name, age);
    }
}
class Human extends Mammal{
    public Human(String Name, int age) {
        super(Name, age);
    }
}
class Reptile extends Animal{
    Reptile(String Name, int age){
        super(Name,age);
    }
}
class EasternBrownSnake extends Reptile{
    public EasternBrownSnake(String Name, int age) {
        super(Name, age);
    }
    boolean isLethalToAdultHumans(){
        return true;
    }
}
class Fish extends Animal{
    Fish(String Name, int age){
        super(Name,age);
    }
}
class GreatWhiteShark extends Fish{
    public GreatWhiteShark(String Name, int age) {
        super(Name, age);
    }
}
class Arachnid extends Animal{
    Arachnid(String Name, int age){
        super(Name,age);
    }
}
class RedBackSpider extends Arachnid{
    public RedBackSpider(String Name, int age) {
        super(Name, age);
    }
    boolean isLethalToAdultHumans(){
        return true;
    }
}

// your code

public class Practice2 {
    public static void main(String[] args) {
        Bird alex = new Albatross("Alex", 39);
        Mammal spot = new Dog("Spot", 7);
        Mammal fred = new FruitBat("Fred", 10);
        Reptile steph = new EasternBrownSnake("Steph", 12);
        Fish bruce = new GreatWhiteShark("Bruce", 40);
        Arachnid charlotte = new RedBackSpider("Charlotte", 1);
        Mammal perry = new Platypus("Perry", 5);
        Mammal bob = new Human("Bob", 20);

        Animal [] animals = {alex, spot, fred, steph, bruce, charlotte, perry, bob};
        for (Animal a: animals) {
            a.print();
            if (a instanceof Mammal) {
                ((Mammal) a).printBloodType();
            }
            if (a.isLethalToAdultHumans()) {
                System.out.print(", and it's lethal!");
            }
            System.out.println();
        }
        System.out.println();
    }
}

/* Write the necessary classes to achieve the following output of the main method.

//Alexis a Albatross, aged 39
Spotis a Dog, aged 7, Warm-Blooded!
Fredis a FruitBat, aged 10, Warm-Blooded!
Stephis a EasternBrownSnake, aged 12, and it's lethal!
Bruceis a GreatWhiteShark, aged 40
Charlotteis a RedBackSpider, aged 1, and it's lethal!
Perryis a Platypus, aged 5, Warm-Blooded!
Bobis a Human, aged 20, Warm-Blooded!

*/

