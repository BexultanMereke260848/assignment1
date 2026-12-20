public class Main{
    public static void main(String[] args ){
        Product[] products = new Product[5];

        Product p1= new Product("headphones", "audio", 20000.0);
        Product p2= new Product("coffee maker", "kitchen", 32067.0);
        Product p3= new Product("sneakers", "footwear", 1991.0);
        Product p4= new Product("power bank", "electronics", 2008.0);
        Product p5= new Product("water bottle", "sport", 2019.0);

        products[0] = p1;
        products[1] = p2;
        products[2] = p3;
        products[3] = p4;
        products[4] = p5;

        System.out.println("Product name");
        for (int i =0; i<products.length;i++){
            System.out.println(products[i].toString());
        }
    }
}