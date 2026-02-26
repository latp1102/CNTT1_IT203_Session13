package demo;

import java.util.*;

public class b1 {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        ArrayList<String> countries = new ArrayList<>();
//        while (true){
//            System.out.println("Nhập tên quốc gia: ");
//            String input = sc.nextLine();
//            if(input.equals("0")){
//                break;
//            }
//            countries.add(input);
//        }
//        for (String c : countries){
//            System.out.print(c);
//        }
//    }
    public static boolean isPrime(int n){
        if(n < 2){
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if(n % i == 0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        Random rd = new Random();
        for (int i = 0; i < 1000; i++) {
            list.add(rd.nextInt(10000) + 1);
        }
        System.out.println("soo nguyên");
        for (int num : list) {
            if(isPrime(num)){
                System.out.print(num + " ");
            }
        }
    }
}
