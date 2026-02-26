

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Collections;
import java.util.Comparator;

public class PatientManager {
    private List<Patient> patients;

    public PatientManager() {
        patients = new ArrayList<>();
    }
    public boolean addPatient(Patient patient){
        if(getPatientById(patient.getId()) != null){
            return false; // đã tồn tại -> không thêm
        }
        return patients.add(patient);
    }

    public Patient getPatientById(int patientId){
        for (Patient patient : patients){
            if (patient.getId() == patientId){
                return patient;
            }
        }
        return null;
    }

    public boolean removePatient(int patientId){
        return patients.remove(getPatientById(patientId));
    }

    public boolean updatePatient(int patientId, Patient updatedPatient){
        //Tìm chỉ số theo id
        int index = -1;
        for(int i=0;i<patients.size();i++){
            if(patients.get(i).getId() == patientId){
                index = i;
                break;
            }
        }

        if(index == -1){
            return false;
        }
        return patients.set(index,updatedPatient)!=null;
    }

    public void sortPatientsByName(){
        if(patients.isEmpty()){
            System.out.println("Chưa có bệnh nhân nào!");
            return;
        }

        Collections.sort(patients, new Comparator<Patient>() {
            @Override
            public int compare(Patient p1, Patient p2) {
                return p1.getFullName().compareToIgnoreCase(p2.getFullName());
            }
        });

        System.out.println("Danh sách bệnh nhân sau khi sắp xếp theo tên:");
        for(Patient patient : patients){
            System.out.println(patient);
        }
    }

    public void displayPatients(){
        if(patients.isEmpty()){
            System.out.println("Chưa có bệnh nhân nào!");
            return;
        }
        System.out.println("Danh sách bệnh nhân: ");
        for(Patient patient : patients){
            System.out.println(patient);
        }
    }
}