/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package latresponsi;

import controller.LoginController;
import view.LoginView;

/**
 *
 * @author tataa
 */
public class LatResponsi {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        

        LoginView view = new LoginView();

        new LoginController(view);
    }
}
  
