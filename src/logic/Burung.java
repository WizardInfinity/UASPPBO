package logic;

import javax.swing.JLabel;

public class Burung extends KarakterVisual {
    
    private int kecepatanY = 0; 
    private final int GRAVITASI = 1; 

    // Constructor
    public Burung(JLabel labelUI) {
        super(labelUI); 
    }

    @Override
    public void perbaruiPosisi() {
        kecepatanY += GRAVITASI; 
        y += kecepatanY;         
        terapkanKeLayar();       
    }

    public void lompat() {
        kecepatanY = -10;
    }

    public void lompat(int kekuatanEkstra) {
        kecepatanY = -10 - kekuatanEkstra; 
    }
}