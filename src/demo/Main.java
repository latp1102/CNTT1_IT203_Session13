package demo;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static ArrayList<Patient> patients = new ArrayList<>();
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int choice;
        do {
            System.out.print("\n===== QUẢN LÝ BỆNH NHÂN =====\n");
            System.out.print("1. Thêm bệnh nhân");
            System.out.print("2. Xóa bệnh nhân");
            System.out.print("3. Cập nhật bệnh nhân");
            System.out.print("4. Tìm kiếm bệnh nhân");
            System.out.print("5. Hiển thị danh sách bệnh nhân");
            System.out.print("6. Kêt thúc chương trình");
            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    break;
                default:
                    System.out.print("Lựa chọn ko hợp lệ");
            }
        }while (choice != 6);
    }
    public static void them(){
        System.out.print("Nhập id: ");
        String id = sc.nextLine();
        for (Patient p : patients){
            if(p.getId().equals(id)){
                System.out.print("Id đã tồn tại");
                return;
            }
        }
        System.out.print("Nhập tên: ");
        String name = sc.nextLine();
        System.out.print("Nhập tuổi: ");
        int age = sc.nextInt();
        System.out.print("Nhập giới tính: ");
        String gender = sc.nextLine();
        System.out.print("Nhập bệnh lý: ");
        String pathology = sc.nextLine();
        patients.add(new Patient(id, name, age, gender, pathology));
    }
    public static void xoa(){
        System.out.print("Nhập id xóa: ");
        String id = sc.nextLine();
        for (int i = 0; i < patients.size(); i++) {
            if (patients.get(i).getId().equalsIgnoreCase(id)) {
                patients.remove(i);
                System.out.println("Đã xóa bệnh nhân");
                return;
            }
        }
    }
    public static void capNhat(){
        System.out.print("Nhập id cập nhật");
        String id = sc.nextLine();
        for (Patient p : patients){
            if(p.getId().equalsIgnoreCase(id)){
                System.out.print("Nhập tên: ");
                p.setName(sc.nextLine());
                System.out.print("Nhập tuổi: ");
                p.setAge(Integer.parseInt(sc.nextLine()));
                System.out.print("Nhập bệnh lý:  ");
                p.setPathology(sc.nextLine());
                System.out.print("Cập nhật thành công");
                return;
            }
        }
        System.out.print("Ko tìm thấy");
    }
    public static void search(){
        System.out.print("Tìm kiếm bệnh nhân: ");
        String name = sc.nextLine();
        for (Patient p : patients){
            if(p.getName().equalsIgnoreCase(name)){
                if(p.getName().toLowerCase().contains(name.toLowerCase())){
                    System.out.println(p);
                };
            }
        }
    }
    public static void displayPatients() {
        if (patients.isEmpty()) {
            System.out.println("Danh sách rỗng!");
            return;
        }
        for (Patient p : patients) {
            System.out.println(p);
        }
    }
}
