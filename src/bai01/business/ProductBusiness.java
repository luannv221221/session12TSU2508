package bai01.business;

import bai01.entity.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProductBusiness {
    private static final List<Product> products = new ArrayList<>();

    public static void addProduct(Scanner scanner){
        Product product = new Product();
        product.inputData(scanner);
        products.add(product);
    }
    public static void displayProducts(){
        for(Product product:products){
            System.out.println(product.toString());
        }
    }
    public static Product findProductById(int id){
        for(Product product:products){
            if(product.getProductId() == id){
                return product;
            }
        }
        return null;
    }
    public static void updateProduct(Scanner scanner){
        System.out.println("Moi ban nhap vao ma san pham can sua ");
        int id = Integer.parseInt(scanner.nextLine());
        Product product = findProductById(id);
        if(product != null){
            System.out.println("Nhap vao ten moi");
            product.setProductName(scanner.nextLine());
            System.out.println("Nhap vao gia moi");
            product.setProductPrice(Float.parseFloat(scanner.nextLine()));
            System.out.println("Nhap vao danh muc moi");
            product.setProductCategory(scanner.nextLine());
            System.out.println("Nhap vao so luong moi");
            product.setQuantity(Integer.parseInt(scanner.nextLine()));
        } else {
            System.err.println("Khong tim thay san pham nao co id = "+id);
        }
    }

    public static void deleteProduct(Scanner scanner){
        System.out.println("Nhap vao ma can xoa");
        int id = Integer.parseInt(scanner.nextLine());
        Product product = findProductById(id);
        if(product != null){
            products.remove(product);
        } else {
            System.err.println("Khong tim thay san pham nao co id = "+id);
        }
    }

    public static void searchProductByName(Scanner scanner){
        System.out.println("Nhap vao ten can tim : ");
        String productName = scanner.nextLine();
        for(Product product : products){
            if (product.getProductName().toLowerCase().contains(productName.toLowerCase())){
                System.out.println(product.toString());
            }
        }
    }

    public static void sortProductByPriceASC(){
        products.sort((o1,o2)-> (int) (o1.getProductPrice() - o2.getProductPrice()));
        System.out.println("Danh sach san pham sap xep theo gia tang dan");
        displayProducts();
    }

    public static void sortProductByQuantityDESC(){
        products.sort((o1,o2)-> (int) (o2.getQuantity() - o1.getQuantity()));
        System.out.println("Danh sach san pham sap xep theo gia tang dan");
        displayProducts();
    }
}
