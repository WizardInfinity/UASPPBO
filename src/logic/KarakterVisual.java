package logic;

import javax.swing.JLabel;

public abstract class KarakterVisual {
    protected JLabel labelUI; 
    protected int x, y;

    // Constructor 
    public KarakterVisual(JLabel labelUI) {
        this.labelUI = labelUI;
        this.x = labelUI.getX(); 
        this.y = labelUI.getY(); 
    }

    public void terapkanKeLayar() {
        labelUI.setLocation(x, y);
    }

    public abstract void perbaruiPosisi();
}