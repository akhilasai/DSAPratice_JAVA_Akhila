package ObjectClass;

class PersonExample implements Cloneable {
    String name;

    PersonExample(String name) {
        this.name = name;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        // Returning a clone of the current object
        return super.clone();
    }
}

public class cloneExample  {


    public static void main(String[] args) throws CloneNotSupportedException {
        //It throws a CloneNotSupportedException if the object's class does not implement the Cloneable interface.

        PersonExample person = new PersonExample("Akhila");

        // Cloning obj1 into obj2
        PersonExample person2 = (PersonExample) person.clone();

        System.out.println(person2.name);
    }
}
