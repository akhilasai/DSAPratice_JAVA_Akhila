package JavaStreams.StreamsSorting;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StreamsListSorting {
    public static void main(String[] args) {
        List<String> fruits = new ArrayList<>();
        fruits.add("Banana");
        fruits.add("Apple");
        fruits.add("Kiwi");

        fruits.stream().sorted(Comparator.naturalOrder()).forEach(System.out::println);

        fruits.stream().sorted().forEach(System.out::println); // by default ascending order.

        //using lambda expressions
        fruits.stream().sorted((a,b)->a.compareTo(b)).forEach(System.out::println);

        //descending order
        System.out.println("Descending Order");
        fruits.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);

        //using lambda expressions
        fruits.stream().sorted((a,b)->b.compareTo(a)).forEach(System.out::println);


        // sort employee by salary in ascending order
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(10,"Akhila",26,40000));
        employees.add(new Employee(10,"Saroja",25,70000));
        employees.add(new Employee(10,"Ravali",25,60000));

        List<Employee> sortingBySalary = employees.stream().sorted(new Comparator<Employee>() {
            @Override
            public int compare(Employee o1, Employee o2) {
                return  (o1.getSalary()-o2.getSalary());
            }
        }).collect(Collectors.toList());
        System.out.println("sortingBySalary"+sortingBySalary);

        List<Employee> sortingBySalaryLambda = employees.stream()
                .sorted((o1, o2) ->(o1.getSalary()-o2.getSalary()))
                .collect(Collectors.toList());
        System.out.println("sortingBySalaryLambda AESC"+sortingBySalaryLambda);

        List<Employee> sortingBySalaryLambda1 = employees.stream()
                .sorted((o1, o2) ->(o2.getSalary()-o1.getSalary()))
                .collect(Collectors.toList());
        System.out.println("sortingBySalaryLambda DESC"+sortingBySalaryLambda1);

        //using Comparator - salary
        List<Employee> sortingBySalaryComparator = employees.stream()
                .sorted(Comparator.comparingInt(Employee::getSalary))
                .collect(Collectors.toList());
        System.out.println("sortingBySalaryComparator AESC"+sortingBySalaryComparator);

        List<Employee> sortingBySalaryComparator2 = employees.stream()
                .sorted(Comparator.comparingInt(Employee::getSalary).reversed())
                .collect(Collectors.toList());
        System.out.println("sortingBySalaryComparator DESC"+sortingBySalaryComparator2);

        //sort by age - AESC
        List<Employee> sortingByage = employees.stream()
                .sorted(Comparator.comparingInt(Employee::getAge))
                .collect(Collectors.toList());
        System.out.println("sortingByage AESC"+sortingByage);

        List<Employee> sortingByageDesc = employees.stream()
                .sorted(Comparator.comparingInt(Employee::getAge).reversed())
                .collect(Collectors.toList());
        System.out.println("sortingByage DESC"+sortingByageDesc);

        //sort by name - ASEC
        List<Employee> sortingByName = employees.stream()
                .sorted(Comparator.comparing(Employee::getName))
                .collect(Collectors.toList());
        System.out.println("sortingByName AESC"+sortingByName);

        List<Employee> sortingByNameDesc = employees.stream()
                .sorted(Comparator.comparing(Employee::getName).reversed())
                .collect(Collectors.toList());
        System.out.println("sortingByName DESC"+sortingByNameDesc);

    }
}
