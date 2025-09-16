package JavaStreams;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SetForEachExample {
    public static void main(String[] args) {
        Set<Personn> personns = new HashSet<>();
        personns.add(new Personn("Akhila",26));
        personns.add(new Personn("Saroja",25));
        personns.add(new Personn("Ravali",25));

        personns.stream().forEach((person)->{
            System.out.println(person.getName());
            System.out.println(person.getAge());
        });
    }
}
