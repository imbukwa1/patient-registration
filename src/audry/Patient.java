/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package audry;

/**
 *
 * @author imbuk
 */
public class Patient extends Person{
 private String gender;
    private String contactno;   
    
    public Patient(String firstname, String lastname, String dob, String gender, String contactno) {
        super(firstname, lastname, dob); // call parent constructor
        this.gender = gender;
        this.contactno = contactno;
    }
    public String getGender() {
        return gender;
    }

    public String getContactno() {
        return contactno;
    }
}
