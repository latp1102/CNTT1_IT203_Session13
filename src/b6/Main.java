package b6;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static List<Medicine> cart = new ArrayList<>();
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== HỆ THỐNG KÊ ĐƠN THUỐC =====");
            System.out.println("1. Thêm thuốc");
            System.out.println("2. Điều chỉnh số lượng");
            System.out.println("3. Xóa thuốc");
            System.out.println("4. In hóa đơn");
            System.out.println("5. Tìm thuốc giá rẻ (< 50.000)");
            System.out.println("6. Thoát");
            System.out.print("Chọn: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    themThuoc();
                    break;
                case 2:
                    capNhatSoLuong();
                    break;
                case 3:
                    xoaThuoc();
                    break;
                case 4:
                    hoaDon();
                    break;
                case 5:
                    giaThuoc();
                    break;
                case 6:
                    System.out.println("Thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        } while (choice != 6);
    }
    public static void themThuoc() {
        System.out.print("Nhập mã thuốc: ");
        String id = sc.nextLine();
        for (Medicine m : cart) {
            if (m.getDrugId().equalsIgnoreCase(id)) {
                System.out.print("Thuốc đã tồn tại. Nhập số lượng thêm: ");
                int extraQty = Integer.parseInt(sc.nextLine());
                m.setQuantity(m.getQuantity() + extraQty);
                System.out.println("Đã cộng dồn số lượng.");
                return;
            }
        }
        System.out.print("Nhập tên thuốc: ");
        String name = sc.nextLine();
        System.out.print("Nhập đơn giá: ");
        double price = Double.parseDouble(sc.nextLine());
        System.out.print("Nhập số lượng: ");
        int qty = Integer.parseInt(sc.nextLine());
        cart.add(new Medicine(id, name, price, qty));
    }
    public static void capNhatSoLuong() {
        while (true) {
            System.out.print("Nhập mã thuốc cần điều chỉnh: ");
            String id = sc.nextLine();
            for (Medicine m : cart) {
                if (m.getDrugId().equals(id)) {
                    System.out.print("Nhập số lượng mới: ");
                    int newQty = Integer.parseInt(sc.nextLine());
                    if (newQty == 0) {
                        cart.remove(m);
                        System.out.println("Thuốc đã bị xóa vì số lượng = 0.");
                    } else {
                        m.setQuantity(newQty);
                        System.out.println("Cập nhật thành công.");
                    }
                    return;
                }
            }
            System.out.println("Không tìm thấy thuốc");
        }
    }
    public static void xoaThuoc() {
        System.out.print("Nhập mã thuốc cần xóa: ");
        String id = sc.nextLine();
        for (Medicine m : cart) {
            if (m.getDrugId().equals(id)) {
                cart.remove(m);
                System.out.println("Đã xóa thuốc khỏi đơn.");
                return;
            }
        }
        System.out.println("Không tìm thấy thuốc");
    }
    public static void hoaDon() {
        if (cart.isEmpty()) {
            System.out.println("Đơn thuốc trống");
            return;
        }
        double total = 0;
        System.out.println("\n===== HÓA ĐƠN =====");
        System.out.printf("%-10s %-20s %-10s %-10s %-15s\n",
                "Mã", "Tên", "Giá", "SL", "Thành tiền");
        for (Medicine m : cart) {
            System.out.println(m);
            total += m.getTotalPrice();
        }
        System.out.printf("TỔNG TIỀN: %.0f VNĐ\n", total);
        cart.clear();
        System.out.println("Đã xóa toàn bộ thuốc sau khi in hóa đơn");
    }
    public static void giaThuoc() {
        boolean found = false;
        System.out.println("Danh sách thuốc giá dưới 50.000");
        for (Medicine m : cart) {
            if (m.getUnitPrice() < 50000) {
                System.out.println(m.getDrugName() + " - " + m.getUnitPrice());
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không có thuốc giá rẻ");
        }
    }
}