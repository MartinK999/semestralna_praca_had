
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package snake99;



/**
 * Trieda GameObject reprezentuje základnu stavebnú jednotku z ktorej sa skladaju všetky elemnety hry. Skladá sa z ObjectTypu, Stvorca a súradníc x,y. 
 * 
 * @author (Martin Krištof) 
 * @version (11.12.2019)
 */
public class GameObject {
    private Stvorec stvorec;
    private ObjectType druhObjektu;

    private int x; //suradcnice na ploche
    private int y;

    /**
     * Parametrický konštruktor triedy GameObject bude slúžiť na vytvorenie inštancií s používateľom definovanými hodnotami atribútov
     * 
     * @param type , typ z enumu ObjectType (EMPTY,APPLE,SNAKE,HEAD)
     * @param x , suradnica x na hracej ploche
     * @param y , suradnica y na hracej ploche
     * 
     * Vytvorenie štvorca ktorý spravuje GameObject.
     */
    GameObject(ObjectType type, int x, int y) {
        this.druhObjektu = type;
        this.x = x;
        this.y = y;

        stvorec = new Stvorec(Game.squareSize,x * Game.squareSize,y * Game.squareSize);
        stvorec.zmenFarbu(this.druhObjektu);
        zobraz();
    }

    /**
     * Metóda zobraz vykreslí štvorec. 
     */
    public void zobraz() {
        stvorec.zobraz();
    }
      
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    /**
     * Metóda setX definuje Vodorovný posun po x osi. Zadane (nové) x - pôvodné x pokial sa rovna 0 vieme ze sa nebude vykonavať pohyb na x osi.
     * Pokial je záporne tak bude posun doľava, pokial kladné doprava.
     */
    public void setX(int x) {
        this.stvorec.posunVodorovne((x - this.x)* Game.squareSize);
        this.x = x;
    }

    /**
     * Metóda setY definuje Zvislý posun po y osi. Zadane (nové) y - pôvodné y pokial sa rovna 0 vieme ze sa nebude vykonavať pohyb na y osi.
     * Pokial je záporne tak bude posun dole, pokial kladné hore.
     */
    public void setY(int y) {
        this.stvorec.posunZvisle((y - this.y)* Game.squareSize);
        this.y = y;
    }

    public Stvorec getStvorec() {
        return this.stvorec;
    }

    public ObjectType getObjectType() {
        return this.druhObjektu;
    }

    /**
     * Metóda setDruhObjektu slúži na zmenu farby GameObjectu(štvorca) pomocou zadaneho ObjectTypu pri vytvarani GameObjectu
     * 
     * @param druhObjektu , typ z enumu ObjectType (EMPTY,APPLE,SNAKE,HEAD)
     */
    public void setDruhObjektu(ObjectType druhObjektu) {
        this.druhObjektu = druhObjektu;
        this.stvorec.zmenFarbu(this.druhObjektu);
    }
}
