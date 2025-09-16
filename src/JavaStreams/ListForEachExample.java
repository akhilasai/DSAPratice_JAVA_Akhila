package JavaStreams;

import java.util.ArrayList;
import java.util.List;

public class ListForEachExample {
    public static void main(String[] args) {
        List<Personn> personns = new ArrayList<>();
        personns.add(new Personn("Akhila",26));
        personns.add(new Personn("Saroja",25));
        personns.add(new Personn("Ravali",25));

        personns.forEach((person)->System.out.println(person.getName()+" " +person.getAge()));
        personns.stream().forEach((person)->System.out.println(person.getName()+" " +person.getAge()));
    }
}

class Personn{
    String name;
    int age;

    public Personn(String name, int age) {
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
        this.age = age;
    }
}
