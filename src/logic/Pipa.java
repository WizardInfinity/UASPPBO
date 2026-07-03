package logic;

import javax.swing.JLabel;


public class Pipa extends KarakterVisual {
    
    private int kecepatanX = 2; 

    // Constructor
    public Pipa(JLabel labelUI) {
        super(labelUI); 
    }
    
    @Override
    public void perbaruiPosisi() {
        x -= kecepatanX; 
        terapkanKeLayar();
    }
    
    public void resetPosisi(int posisiXBaru, int posisiYBaru) {
        this.x = posisiXBaru;
        this.y = posisiYBaru;
        terapkanKeLayar();
    }
}