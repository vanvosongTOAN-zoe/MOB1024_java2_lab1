public class Product {
    private String id;
    private String name;
    private double basePrice;

    public Product(String id, String name, double basePrice){
        if(id != null && !id.isEmpty()) this.id = id;
        this.name = name;
        if(basePrice >= 0) this.basePrice = basePrice;
    }

    public double getBasePrice(){
        return basePrice;
    }

    public double finalPrice(){
        return basePrice;
    }

    public String toString(){
        return id + " - " + name + " - " + finalPrice();
    }
}