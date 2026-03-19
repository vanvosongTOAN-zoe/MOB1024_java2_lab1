public class Sanpham {
    public static void main(String[] args) {

        Product[] p = new Product[5];

        for(Product x : p){
            System.out.println(x);
        }

        Product max = p[0];

        for(Product x : p){
            if(x.finalPrice() > max.finalPrice()){
                max = x;
            }
        }

        System.out.println("Gia cao nhat: " + max);
    }
}