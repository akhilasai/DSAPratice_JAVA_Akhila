package JavaStreams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StreamsFilterExample {
    public static void main(String[] args) {
        //Traditional way
        List<Product> list = new ArrayList<>();
        for(Product product:getProducts()){
            if(product.getPrice()>25000f){
                list.add(product);
            }
        }

        for (Product product:list){
            System.out.println(product.toString());
        }

        //using StreamAPI
        List<Product> filterList = getProducts().stream().filter(product -> product.getPrice()>25000f)
                .collect(Collectors.toList());
        System.out.println(filterList);
        filterList.forEach(System.out::println);

        //without using list to store the filter elements
        getProducts().stream().filter(product -> product.getPrice()>25000f).forEach(System.out::println);
    }

    private static List<Product> getProducts(){
        List<Product> productList = new ArrayList<>();
        productList.add(new Product(1,"HP",25000f));
        productList.add(new Product(1,"DELL",35000f));
        productList.add(new Product(1,"LENOVA",45000f));
        productList.add(new Product(1,"ACER",55000f));
        return productList;
    }
}
class Product{
    private int id;
    private String name;
    private float price;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public Product(int id, String name, float price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}
