package logic;

import javax.swing.JLabel;

public class SistemGame {
    
    public static boolean cekTabrakan(JLabel burung, JLabel pipa) {
        
        return burung.getBounds().intersects(pipa.getBounds());
    }
    
    
    public static boolean cekJatuh(JLabel burung, int batasBawahLayar) {
        return burung.getY() >= batasBawahLayar;
    }
    
    public static boolean cekNabrakAtap(JLabel burung) {
        return burung.getY() <= 0;
    }
}