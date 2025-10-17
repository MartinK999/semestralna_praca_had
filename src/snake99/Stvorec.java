/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package snake99;

import javax.swing.border.EmptyBorder;
import java.awt.Rectangle;
import java.util.HashMap;

/**
 * Štvorec, s ktorým možno pohybovať a nakreslí sa na plátno.
 * 
 * @author  Michael Kolling and David J. Barnes
 * @version 1.0  (15 July 2000)
 */

public class Stvorec {
   
    
    private int strana;
    private int lavyHornyX;
    private int lavyHornyY;
    private String farba;
    private boolean jeViditelny;

    /**
     * Vytvor nový štvorec preddefinovanej farby na preddefinovanej pozícii.
     */
    public Stvorec(int size, int x , int y) {
       
        
        this.strana = size;
        this.lavyHornyX = x;
        this.lavyHornyY = y;
      
        
    }

    /**
     * (Štvorec) Zobraz sa.
     */
    public void zobraz() {
        this.jeViditelny = true;
        this.nakresli();
    }

    /**
     * (Štvorec) Posuň sa vodorovne o dĺžku danú parametrom.
     */
    public void posunVodorovne(int vzdialenost) {
        this.zmaz();
        this.lavyHornyX += vzdialenost;
        this.nakresli();
    }

    /**
     * (Štvorec) Posuň sa zvisle o dĺžku danú parametrom.
     */
    public void posunZvisle(int vzdialenost) {
        this.zmaz();
        this.lavyHornyY += vzdialenost;
        this.nakresli();
    }

    /** 
     * (Štvorec) Zmeň farbu na hodnotu danú parametrom zo switchu.
     */
    public void zmenFarbu( ObjectType type) {
        switch (type) {
            case EMPTY:
                this.farba = "white";
                break;
            case APPLE:
                this.farba = "red";
                break;
            case SNAKE:
                this.farba = "black";
                break;
            case HEAD:
                this.farba = "magenta";
                break;
        }

        this.nakresli();
    }

    /*
     * Draw the square with current specifications on screen.
     */
    public void nakresli() {
        if (this.jeViditelny) {
            Platno canvas = Platno.dajPlatno();
            canvas.draw(this, this.farba,
                        new Rectangle(this.lavyHornyX, this.lavyHornyY, this.strana, this.strana));
            canvas.wait(10);
        }
    }

    /*
     * Erase the square on screen.
     */
    private void zmaz() {
        if (this.jeViditelny) {
            Platno canvas = Platno.dajPlatno();
            canvas.erase(this);
        }
    }

   
}
