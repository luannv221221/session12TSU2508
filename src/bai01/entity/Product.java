package bai01.entity;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Product {
    private int productId;
    private String productName;
    private float productPrice;
    private int quantity;
    private String productCategory;
    private static Set<String> productNames = new HashSet<>();
    private static int count = 1;
    public Product() {
        this.productId = count++;
    }

    public Product(int productId, String productName, float productPrice, int quantity, String productCategory) {
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
        this.quantity = quantity;
        this.productCategory = productCategory;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public float getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(float productPrice) {
        this.productPrice = productPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getProductCategory() {
        return productCategory;
    }

    public void setProductCategory(String productCategory) {
        this.productCategory = productCategory;
    }

    public void inputData(Scanner scanner) {
        
        while (true) {
            System.out.println("Nhap vao ten san pham");
            String productName = scanner.nextLine();
            if (productName.length() <= 10 || productName.length() >= 50) {
                System.err.println("Ten san pham tu 10 - 50 ky tu");
            } else if (productNames.contains(productName)) {
                System.err.println("Ten da ton tai ");
            } else {
                this.productName = productName;
                productNames.add(productName);
                break;
            }
        }

        while (true) {
            try {
                System.out.println("Nhap vao gia san pham");
                float productPrice = Float.parseFloat(scanner.nextLine());
                if(productPrice <= 0) {
                    System.err.println("Gia phai lon hon 0");
                } else {
                    this.productPrice = productPrice;
                    break;
                }
            } catch(Exception e) {
                System.err.println("Gia phai so ");
            }
        }

        System.out.println("Nhap vao danh muc san pham ");
        this.productCategory = scanner.nextLine();
        System.out.println("Nhap vao so luong san pham");
        this.quantity = Integer.parseInt(scanner.nextLine());
    }

    @Override
    public String toString() {
        return "Product{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", productPrice=" + productPrice +
                ", quantity=" + quantity +
                ", productCategory='" + productCategory + '\'' +
                '}';
    }
}
