package com.mycompany.presensia;

public class PRESENsia {

    public static void main(String[] args) {
        // Baris ini akan memanggil dan menampilkan Dashboard yang Anda buat
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MainDashboard().setVisible(true);
            }
        });
    }
}