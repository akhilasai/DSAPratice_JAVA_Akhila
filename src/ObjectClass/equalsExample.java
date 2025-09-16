package ObjectClass;

class Product {
    int id;

    Product(int id) {
        this.id = id;
    }

//    @Override
//    public boolean equals(Object obj) {
//        if(this == obj){
//            System.out.println("Objects are equal");
//        }
//        if(obj == null || obj.getClass()!= this.getClass())
//            return false;
//        // type casting of the argument.
//        Product p = (Product) obj;
//        System.out.println(p.hashCode());
//        return this.id == p.id;
//    }


//    public int hashCode(){
//        return this.id;
//    }
}

public class equalsExample {
    public static void main(String[] args) {
        Product product1 = new Product(2);
        Product product2 = new Product(2);
        System.out.println(product1.hashCode());
        System.out.println(product2.hashCode());
        System.out.println(product1.equals(product2));//false
        System.out.println(product1.getClass());
//        boolean b = compare(product1,product2);
    }
}
