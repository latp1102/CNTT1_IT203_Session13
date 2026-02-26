package b5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static ArrayList<Patient> patientList = new ArrayList<>();
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int choice;
        do{
            System.out.println("\n===== QUẢN LÝ BỆNH NHÂN =====\n");
            System.out.println("1. Tiếp nhận bệnh nhân");
            System.out.println("2. Cập nhật chuẩn đoán");
            System.out.println("3. Xuất hiện");
            System.out.println("4. Sắp xếp danh sách");
            System.out.println("5. Thoát chương trình");
            System.out.println("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice){
                case 1:
                    them();
                    break;
                case 2:
                    capNhat();
                    break;
                case 3:
                    xuatVien();
                    break;
                case 4:
                    sapXep();
                    break;
                case 5:
                    System.out.println("Thoát chương trình");
                    break;
                default:
                    System.out.println("Không hợp lệ");
                    break;
            }
        }while(choice != 5);
    }
    public static void them(){
        System.out.print("Nhập id: ");
        String id = sc.nextLine();
        for (Patient p : patientList){
            if(p.getId().equalsIgnoreCase(id)){
                System.out.println("Id đã tồn tại");
                return;
            }
        }
        System.out.print("Nhập họ tên");
        String name = sc.nextLine();
        System.out.print("Nhập cuối");
        int age = Integer.parseInt(sc.nextLine());
        System.out.print("Nhập chuẩn đoán");
        String diagnosis = sc.nextLine();
        patientList.add(new Patient(id, name, age, diagnosis));
    }
    public static void capNhat(){
        System.out.print("Nhập id cần cập nhật: ");
        String id = sc.nextLine();
        for(Patient p : patientList){
            if(p.getId().equals(id)){
                System.out.print("Nhập chuẩn đoán mới: ");
                p.setDiagnosis(sc.nextLine());
                System.out.print("Cập nhâ thành công");
                return;
            }
        }
        System.out.print("Không tìm thấy bệnh nhân");
    }
    public static void xuatVien(){
        System.out.print("Nhập cần xuất hiện");
        String id = sc.nextLine();
        for (int i = 0; i < patientList.size(); i++){
            patientList.remove(i);
            System.out.print("Xuất viện thành công");
            return;
        }
    }
    public static void sapXep(){
        Collections.sort(patientList, new Comparator<Patient>(){
            @Override
            public int compare(Patient p1, Patient p2){
                if(p2.getAge() != p1.getAge()){
                    return p2.getAge() - p1.getAge();
                }
                return p1.getFullName().compareToIgnoreCase(p2.getFullName());
            }
        });
        System.out.println("\n=== Danh sách sau khi sắp xếp ===\n");
        for (Patient p : patientList){
            System.out.println(p);
        }
    }
}

