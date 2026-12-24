package ra;

import ra.business.ProductBusiness;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ProductBusiness business = new ProductBusiness();

        while (true) {
            System.out.println("\n*********************QUẢN LÝ SẢN PHẨM********************");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Danh sách sản phẩm");
            System.out.println("3. Cập nhật sản phẩm theo mã sản phẩm");
            System.out.println("4. Xóa sản phẩm theo mã sản phẩm");
            System.out.println("5. Tìm kiếm sản phẩm theo tên");
            System.out.println("6. Sắp xếp sản phẩm theo giá tăng dần");
            System.out.println("7. Sắp xếp sản phẩm theo số lượng giảm dần");
            System.out.println("8. Thoát");
            System.out.println("Lựa chọn của bạn:");

            switch (scanner.nextLine().trim()) {
                case "1": business.add(scanner); break;
                case "2": business.display(); break;
                case "3": business.update(scanner); break;
                case "4": business.delete(scanner); break;
                case "5": business.searchByName(scanner); break;
                case "6": business.sortByPrice(); break;
                case "7": business.sortByQuantity(); break;
                case "8": System.out.println("Tạm biệt!"); return;
                default:  System.out.println("Vui lòng chọn từ 1 đến 8 !");
            }
        }
    }
}