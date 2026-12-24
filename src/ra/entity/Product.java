package ra.entity;

import java.util.Scanner;

public class Product {
    private static int nextId = 1; // dùng để tự tăng mã

    private int productId;
    private String productName;
    private float price;
    private String category;
    private int quantity;

    public Product() {
        this.productId = nextId++;
    }

    public Product(int productId, String productName, float price, String category, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.category = category;
        this.quantity = quantity;
        if (productId >= nextId) {
            nextId = productId + 1;
        }
    }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    public float getPrice() { return price; }
    public void setPrice(float price) { this.price = price; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public void inputData(Scanner scanner) {
        inputProductName(scanner);
        inputPrice(scanner);
        inputCategory(scanner);
        inputQuantity(scanner);
    }

    public void inputProductName(Scanner scanner) {
        while (true) {
            System.out.println("Nhập tên sản phẩm (10-50 ký tự):");
            String value = scanner.nextLine().trim();
            if (value.length() >= 10 && value.length() <= 50) {
                productName = value;
                return;
            }
            System.out.println("Tên sản phẩm phải từ 10 đến 50 ký tự !");
        }
    }

    private void inputPrice(Scanner scanner) {
        while (true) {
            System.out.println("Nhập giá sản phẩm:");
            try {
                float value = Float.parseFloat(scanner.nextLine().trim());
                if (value > 0 && !Float.isInfinite(value)) {
                    price = value;
                    return;
                }
                System.out.println("Giá phải lớn hơn 0 !");
            } catch (NumberFormatException e) {
                System.out.println("Giá phải là số !");
            }
        }
    }

    private void inputCategory(Scanner scanner) {
        while (true) {
            System.out.println("Nhập loại sản phẩm (tối đa 200 ký tự):");
            String value = scanner.nextLine().trim();
            if (!value.isEmpty() && value.length() <= 200) {
                category = value;
                return;
            }
            System.out.println("Loại sản phẩm không được trống và tối đa 200 ký tự !");
        }
    }

    private void inputQuantity(Scanner scanner) {
        while (true) {
            System.out.println("Nhập số lượng tồn kho:");
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value >= 0) {
                    quantity = value;
                    return;
                }
                System.out.println("Số lượng phải lớn hơn hoặc bằng 0 !");
            } catch (NumberFormatException e) {
                System.out.println("Số lượng phải là số nguyên !");
            }
        }
    }

    @Override
    public String toString() {
        return String.format("Mã: %d | Tên: %s | Giá: %.2f | Loại: %s | Tồn kho: %d",
                productId, productName, price, category, quantity);
    }
}
