package ObjectClass;

// Java program to Illustrate
// working of toString() method

 class Person
{

    String name;
    String age;

    Person(String name, String age) {
        this.name = name;
        this.age = age;

    }
}
class Employeee {
    String name;
    int id ;

    public Employeee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    @Override
    public String toString() {
        return "Employee [name=" + name + ", id=" + id + "]";
    }
}

public class toStringExample {
    public static void main(String[] args) {

        Person g1 = new Person("Geeks", "22");

        // printing the hashcode of the objects
        System.out.println(g1.toString());

        Employeee employee = new Employeee("Akhila",6146);
        System.out.println(employee);//Calls p.toString() automatically
    }
}

