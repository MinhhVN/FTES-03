package productmanagement;

import java.util.Scanner;

public class Product {
   public String productID;
    String productName;
    double productPrice;
    double productDiscount;
    
    public static void main(String[] args) {  
    }
    
    public void enterInfo(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập mã sản phẩm: ");
        this.productID = sc.nextLine();
        System.out.println("Nhập tên sản phẩm: ");
        this.productName = sc.nextLine();
        System.out.println("Nhập giá gốc: ");
        this.productPrice = sc.nextDouble();
        System.out.println("Nhập % giảm giá: ");
        this.productDiscount = sc.nextDouble();
        
        
    }
        public double getFinalPrice(){
        double finalPrice = this.productPrice - (this.productPrice*this.productDiscount/100);
         return finalPrice;
        
    }
    
   public void showInfo(){
    System.out.println("\n--- Thông tin sản phẩm ---");
    System.out.printf("\nMã: %s", this.productID);
    System.out.printf("\nTên: %s", this.productName);
    System.out.printf("\nGiá gốc: %.1f", this.productPrice);
    System.out.printf("\nGiá sau giảm: %.1f", getFinalPrice());
       System.out.println("\nCửa hàng FunnyCode – FPT University");
}

    public Product(String productID, String productName, double productPrice, double productDiscount) {
        this.productID = productID;
        this.productName = productName;
        this.productPrice = productPrice;
        this.productDiscount = productDiscount;
    }

    public String getProductID() {
        return productID;
    }

    public void setProductID(String productID) {
        this.productID = productID;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    public double getProductDiscount() {
        return productDiscount;
    }

    public void setProductDiscount(double productDiscount) {
        this.productDiscount = productDiscount;
    }
    
    
    
}
