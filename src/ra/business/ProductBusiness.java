package ra.business;

import ra.entity.Product;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class ProductBusiness {
    private final List<Product> products = new ArrayList<>();

    public void add(Scanner scanner) {
        Product p = new Product();
        p.inputData(scanner);
        checkDuplicateName(p, scanner);
        products.add(p);
        System.out.println("Thêm sản phẩm thành công.");
    }

    public void display() {
        if (products.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }
        products.forEach(p -> System.out.println(p));
    }

    public void update(Scanner scanner) {
        Product p = findById(scanner);
        if (p == null) {
            System.out.println("Không tìm thấy mã sản phẩm.");
            return;
        }
        p.inputData(scanner);
        checkDuplicateName(p, scanner);
        System.out.println("Cập nhật thành công.");
    }

    public void delete(Scanner scanner) {
        Product p = findById(scanner);
        if (p == null) {
            System.out.println("Không tìm thấy mã sản phẩm.");
            return;
        }
        products.remove(p);
        System.out.println("Xóa thành công.");
    }

    public void searchByName(Scanner scanner) {
        System.out.println("Nhập tên cần tìm:");
        String keyword = scanner.nextLine().trim().toLowerCase();
        List<Product> result = products.stream()
                .filter(p -> p.getProductName().toLowerCase().contains(keyword))
                .toList();

        if (result.isEmpty()) {
            System.out.println("Không tìm thấy sản phẩm.");
        } else {
            result.forEach(p -> System.out.println(p));
        }
    }

    public void sortByPrice() {
        products.sort(Comparator.comparing(Product::getPrice));
        display();
    }

    public void sortByQuantity() {
        products.sort(Comparator.comparing(Product::getQuantity).reversed());
        display();
    }

    // Bắt nhập lại nếu tên trùng với sản phẩm khác
    private void checkDuplicateName(Product current, Scanner scanner) {
        while (products.stream().anyMatch(p -> p != current
                && p.getProductName().equalsIgnoreCase(current.getProductName()))) {
            System.out.println("Tên sản phẩm đã tồn tại !");
            current.inputProductName(scanner);
        }
    }

    private Product findById(Scanner scanner) {
        while (true) {
            System.out.println("Nhập mã sản phẩm:");
            try {
                int id = Integer.parseInt(scanner.nextLine().trim());
                return products.stream()
                        .filter(p -> p.getProductId() == id)
                        .findFirst()
                        .orElse(null);
            } catch (NumberFormatException e) {
                System.out.println("Mã sản phẩm phải là số nguyên !");
            }
        }
    }
}
