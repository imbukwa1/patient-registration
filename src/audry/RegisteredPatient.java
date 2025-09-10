/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package audry;

/**
 *
 * @author imbuk
 */
public class RegisteredPatient extends Patient {
    private String patientID;
    private String address;

    public RegisteredPatient(String firstname, String lastname, String dob, String gender,
                             String contactno, String patientID, String address) {
        super(firstname, lastname, dob, gender, contactno);
        this.patientID = patientID;
        this.address = address;
    }
    
     public String getPatientID() {
        return patientID;
    }

    public String getAddress() {
        return address;
    }
}
