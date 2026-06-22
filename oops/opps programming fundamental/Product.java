class Product{
    static double discount=10;
    String productName;
    double price;
    int quantity;
    final int productID;

    Product(int productID,String productName,double price,int quantity){
        this.productID=productID;
        this.productName=productName;
        this.price=price;
        this.quantity=quantity;
    }

    static void updateDiscount(double d){
        discount=d;
    }
}