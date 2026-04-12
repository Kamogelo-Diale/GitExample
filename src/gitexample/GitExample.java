/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gitexample;

/**
 *
 * @author Student
 */
class Login {

    String StorePin;
    String StoreEmail;
    String StoreId;

    boolean checkPin(String pin) {

        if (pin.length() == 4 && pin.matches("\\d+")) {
            return true;
        } else {
            System.out.println("pin must be exactly 4 digits");
            return true;
        }
    }

    boolean checkEmail(String Email) {
        if (Email.contains("@")&& Email.contains(".") ){
        return true;
        }
        else{
        System.out.println("email must contain @ sign and .");
        return true;
        }
    }

    boolean checkId() {
        return true;
    }
    
    public String registerUser(){
        
    }
}




public class GitExample {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

    }

}
