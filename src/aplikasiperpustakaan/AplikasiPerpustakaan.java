/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package aplikasiperpustakaan;
import tampilan.formLogin; 
/**
 *
 * @author indra
 */
public class AplikasiPerpustakaan {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         javax.swing.SwingUtilities.invokeLater(() -> {
            new formLogin().setVisible(true); // ganti Login dengan nama form awal kamu
        });
    }
    
}
