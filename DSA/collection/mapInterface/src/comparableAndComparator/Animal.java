package comparableAndComparator;

public abstract class Animal {

    int age;

    int weight;

    public Animal(int age, int weight) {
        this.age = age;
        this.weight = weight;
    }
}

class Dog extends Animal {


    String breed;
    String name;


    public Dog(int age, int weight, String breed, String name) {
        super(age, weight);
        this.breed = breed;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Dog{" +
                "breed='" + breed + '\'' +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", weight=" + weight +
                '}';
    }

//    @Override
//    public int compareTo(Dog o) {
//        if(this.age == o.age) {
//            return this.name.compareTo(o.name);
//        }
//        return this.age - o.age;
//    }
}
