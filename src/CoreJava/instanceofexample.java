package CoreJava;

class Animal {}
class Dog extends Animal {}

interface Vehicle {}
class Car implements Vehicle {}

public class instanceofexample {
        public static void main(String[] args) {
            Animal a = new Dog();  // upcasting

            System.out.println(a instanceof Dog);    // true
            System.out.println(a instanceof Animal); // true
            System.out.println(a instanceof Object); // true

            String s = null;

            System.out.println(s instanceof String);// instanceof returns false if the reference is null

            Vehicle v = new Car();

            System.out.println(v instanceof Car);      // true
            System.out.println(v instanceof Vehicle);  // true

            Object obj = "Hello World";

            if (obj instanceof String str) {
                System.out.println(str.toUpperCase()); // no explicit cast needed
            }

        }

}
