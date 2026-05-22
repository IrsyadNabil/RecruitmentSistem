package ptoop;

import View.MainView;

/**
 * PToop — Entry point program Sistem Rekrutmen PT. OOP.
 *
 * Kelas_NIM_Nama : [ISI DENGAN KELAS_NIM_NAMA KAMU]
 */
public class PToop {

    public static void main(String[] args) {
        // Jalankan GUI di Event Dispatch Thread (best practice Swing)
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MainView();
            }
        });
    }    
}
