package b2;

import java.util.*;

public class Medicine {
    public static List<String> remove(List<String> input){
        List<String> uniqueList = new ArrayList<>();
        for(String t: input){
            if(!uniqueList.contains(t)){
                uniqueList.add(t);
            }
        }
        Collections.sort(uniqueList);
        return uniqueList;
    }
    public static void main(String[] args) {
        List<String> medicines = Arrays.asList(
                "Paracetamol",
                "Ibuprofen",
                "Panadol",
                "Paracetamol",
                "Aspirin",
                "Ibuprofen"
        );
        System.out.println(medicines);
        List<String> result = remove(medicines);
        System.out.println(result);
    }
}
