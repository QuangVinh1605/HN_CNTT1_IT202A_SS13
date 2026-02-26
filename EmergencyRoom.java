import java.util.LinkedList;

class EmergencyRoom {
    private LinkedList<String> queue = new LinkedList<>();
    public void patientCheckIn(String name) {
        queue.addLast(name);
    }

    public void emergencyCheckIn(String name) {
        queue.addFirst(name);
    }

    public void treatPatient() {
        if (!queue.isEmpty()) {
            String patient = queue.pollFirst();

            if (patient.equals("C")) {
                System.out.println("Đang cấp cứu: " + patient);
            } else {
                System.out.println("Đang khám: " + patient);
            }
        } else {
            System.out.println("Hàng đợi trống!");
        }
    }

    public static void main(String[] args) {
        EmergencyRoom er = new EmergencyRoom();

        er.patientCheckIn("A");    // A đến trước
        er.patientCheckIn("B");    // B đến sau A
        er.emergencyCheckIn("C");  // C nguy kịch, chen lên đầu

        er.treatPatient();
        er.treatPatient();
        er.treatPatient();
    }
}