package comparableAndComparator;

import java.util.*;

public class LearnComparableAndComparator {

    public static void main(String[] args) {

        Animal dog1 = new Dog(5,15,"German Shepherd", "Leo");
        Animal dog2 = new Dog(3,12,"Rott", "trump");
        Animal dog3 = new Dog(9, 30, "Poodle", "Sara");
        Animal dog4 = new Dog(9, 30, "Poodle", "Jackie");


        List<Animal> dogs = new ArrayList<>();

        dogs.add(dog1);
        dogs.add(dog2);
        dogs.add(dog3);
        dogs.add(dog4);

        System.out.println(dogs);

        dogs.sort(Comparator.comparing((Animal d) -> d.age)
                .thenComparing(d -> ((Dog) d).name ));


        System.out.println(dogs);







    }
}
