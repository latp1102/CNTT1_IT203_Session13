package b4;

import java.util.LinkedList;

public class EmergencyRoom {
    private LinkedList<String> queue;
    public EmergencyRoom(){
        queue = new LinkedList<>();
    }
    public void patientCheckIn(String name){
        queue.addLast(name);
        System.out.println(name + " đã check-in thường");
    }
    public void emergencyCheckIn(String name){
        queue.addFirst(name);
        System.out.println(name + " đã check-in cấp cứu");
    }
    public void treatPatient(){
        if(queue.isEmpty()){
            System.out.println("Không còn bệnh nhân");
            return;
        }
        String patient = queue.removeFirst();
        System.out.println("Đang khám: " + patient);
    }
    public static void main(String[] args) {
        EmergencyRoom er = new EmergencyRoom();
        er.patientCheckIn("A");
        er.patientCheckIn("B");
        er.patientCheckIn("C");
        System.out.println();
        er.treatPatient();
        er.treatPatient();
        er.treatPatient();
    }
}
