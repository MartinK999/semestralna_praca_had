/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package snake99;

import java.awt.*;
import java.util.ArrayList;
import java.util.Random;


/**
 * Trieda Game reprezentuje celú hru, ktorá sa skladá z množiny GameObjectov. Keďže sa situácia s hadíkom mení
 * a pribúdajú nové časti hadík, zoznam GameObjectov sa bude uchovávať v kontajneri typu ArrayList.
 * Zadefinovanie GameObjectu jablka, skóre, finálnej veľkosti hracej plochy a veľkosti GameObjectu. 
 * 
 * @author (Martin Krištof) 
 * @version (11.12.2019)
 */
public class Game {
    public static final int boardWidth=30;
    public static final int squareSize=30;

    private Platno platno;
    private Smer smer;
    private Manazer manazer;

    private GameObject apple;
    private ArrayList <GameObject> hadica;
    private int score;

    /**
     * Parametrický konštruktor triedy Game bude slúžiť na vytvorenie inštancií s používateľom definovanými hodnotami atribútov.
     * Vytvorenie nového platna. Veľkosť zadefinovaná využitím finálny veľkosťí boardWidth a squareSize.
     * Vytvorenie ArrayListu GameObjectov hadica.
     * Určenie smeru hadíka hneď po spustení hry.
     * Nadstavenie skóre na 0.
     * Zobraziť prvé jablko hneď po spustení hry na pevnej pozicii x = 8 ,y = 5.
     * Vytvorenie základného hadíka o veľkosti 4. Vďaka GameObjectov ktoré su z ArrayListu hadica. 
     */
    public Game(Manazer manazer) {
        Random rng = new Random();

        this.manazer = manazer;
        this.platno = new Platno("Snake", Game.boardWidth * Game.squareSize, Game.boardWidth * Game.squareSize, Color.WHITE);
        this.hadica = new ArrayList<>();
        this.smer = Smer.RIGHT;
        this.score = 0;
        this.apple = new GameObject(ObjectType.APPLE, 8,5);

        this.hadica.add(new GameObject(ObjectType.HEAD, 8,3));
        this.hadica.add(new GameObject(ObjectType.SNAKE,7,3));
        this.hadica.add(new GameObject(ObjectType.SNAKE,6,3));
        this.hadica.add(new GameObject(ObjectType.SNAKE,5,3));
    }

    /**
     * Metóda tik zabezpečuje nekonečnú hernú slučku.
     * V prvom rade zabezpečuje neustáli pohyb hadíka.
     * Pokial príjde na jablko tak sa zväčší a objaví sa nové jablko.
     * Pokial narazí hra sa skončí. 
     */
    public void tik() {
        moveSnake();
        if(checkApple()) {
            plusSize();
            spawnApple();
        }
        if (hasCollided()) {
            gameOver();
        }

    }

    /**
     * Metóda plusSize nám zväčśí hadíka.
     * Zadefinujem si poslednú a predposlednú časť hadíka.
     * xDiff nám zistí či sa pohyb na konci hada vykonáva na x osi.
     * yDiff to isté len na y osi.
     * 
     * Pokial sa vykonáva pohyb na x osi ciže rozdiel poslednej a predposlednej časti nie je 0 tak
     * sa vytvorí nový GameObject v Arrayliste hadica a k poslednej časti na x osi sa pričíta ten rozdiel buď -1 ak ide doprava a 1 doľava.
     * Pokial nie je odlišné x tak y musí. Takže sa znova vytvorí nový GameObject k poslednej časti na y osi sa pričíta ten rozdiel buď -1 ak ide dole a 1 hore.
     */
    private void plusSize() {
        GameObject zadok = this.hadica.get(this.hadica.size() - 1);
        GameObject pred = this.hadica.get(this.hadica.size() - 2);
        int xDiff = zadok.getX() - pred.getX();
        int yDiff = zadok.getY() - pred.getY();

        if (xDiff != 0) { //vodorovne
            this.hadica.add(new GameObject(ObjectType.SNAKE, zadok.getX() + xDiff, zadok.getY()));
        } else  { //zvislo
            this.hadica.add(new GameObject(ObjectType.SNAKE, zadok.getX(), zadok.getY() + yDiff));
        }
    }


    /**
     * Metóda spawnApple zaručí objavenie sa jablka na nahodnej pozicií.
     * Súradnice x ,y sa vygenerujú náhodne ale použijeme na ne ešte modulo boardWidth aby sa nové jablo nevykreslilo mimo hraciu plochu + celé číslo bude
     * v absolútnej hodnote aby nebolo záporné.
     * Vďaka For metóde zistíme či nové náhodne vygenerované suradnice jablka sa nezhoduju so súradnicami GameObjectov z Arraylistu hadica ciže hadíkom.
     * Pokial nie tak sa vykoná metóda spawnApple a zada jablku jeho x a y kde sa ma vykresliť.
     * Pokial áno tak return spusťi proces generovania súradníc odznova.
     */
    private void spawnApple() {
        Random rng = new Random();
        int x = Math.abs(rng.nextInt() % boardWidth);
        int y = Math.abs(rng.nextInt() % boardWidth);

        for (GameObject had : this.hadica) {
            if (had.getX() == x && had.getY() == y) {
                spawnApple();
                return;
            }
        }

        this.apple.setX(x);
        this.apple.setY(y);
    }

    /**
     * Metóda checkApple overuje či sa hlava hadíka nachádza na jablku.
     * Zadefinujeme si hlavu hadíka.
     * Pokial súradnice hlavy a jablka budú zhodné tak pripíše sa skóre.
     */
    private boolean checkApple() {
        GameObject head = hadica.get(0);
        if ((head.getX() == apple.getX() && head.getY() == apple.getY())) {
            this.score++;
            return true;
        }
        return false;
    }


    /**
     * Metóda hasCollided overuje či hlava hadíka kolidovala buď so sebou alebo okrajom hracej plochy.
     * Zadefinujeme si hlavu hadíka.
     * Pokial súradnice hlavy sú v rozmedzí x a y hracej plochy tak je to v poriadku inak koliduje.
     * 
     * Pokial súradnice hlavy sa zhodujú so súradnicami hadíkovho tela tak koliduje.
     */
    private boolean hasCollided() {
        GameObject head = hadica.get(0);
        if (head.getX() < 0 || head.getX() >= boardWidth  ||
            head.getY() < 0 || head.getY() >= boardWidth) {
            return true;
        }

        for (int i = 1; i < hadica.size() - 1 ; i++) {
            GameObject had = hadica.get(i);
           if (head.getX() == had.getX() && head.getY() == had.getY()) {
               return true;
           }
        }

        return false;
    }

    /**
     * Metóda moveSnake zabezpečuje pohyb hadíka.
     * 
     * Zadefinujeme si hlavu hadíka. tak isto aj setDruhObjektu vďaka čomu meníme farbu.
     * Zadefinujeme si zadok hadíka.
     * 
     * switch s parametrom smer nám vyberie case podĺa stlačenej klávesy.
     * Vždy sa nadstavujú nové súradnice zadku podĺa hlavy pretože nakoniec pôjde zadok na miesto hlavy.
     */
    private void moveSnake() {
        GameObject hlava = this.hadica.get(0);
        hlava.setDruhObjektu(ObjectType.SNAKE);
        GameObject zadok = this.hadica.remove(this.hadica.size() - 1);
        zadok.setDruhObjektu(ObjectType.HEAD);

        switch (this.smer) {
            case UP:
                zadok.setY(hlava.getY() - 1);
                zadok.setX(hlava.getX());
                break;
            case DOWN:
                zadok.setY(hlava.getY() + 1);
                zadok.setX(hlava.getX());
                break;
            case RIGHT:
                zadok.setX(hlava.getX() + 1);
                zadok.setY(hlava.getY());
                break;
            case LEFT:
                zadok.setX(hlava.getX() - 1);
                zadok.setY(hlava.getY());
                break;
        }

        this.hadica.add(0, zadok);
    }

    /**
     * Metóda gameOver zavolá metodu zrus a vypsScore.
     */
    private void gameOver() {
        zrus();
        vypisScore();
    }

    /**
     * Metóda zrus zruši spravovanie hry manažérom.
     */
    public void zrus() {
        this.manazer.prestanSpravovatObjekt(this);
    }

    /**
     * Metóda posunDole nám zavola KeyEvent.VK_DOWN do manazera a Smer.DOWN z enumu smerov teda znamena posuň dole.
     * Samozrejme pokial nie je pohyb hore.
     */
    public void posunDole() {
        if (this.smer != Smer.UP)
            this.smer = Smer.DOWN;
    }

    /**
     * Metóda posunHore nám zavola KeyEvent.VK_UP do manazera a Smer.UP z enumu smerov teda znamena posuň hore.
     * Samozrejme pokial nie je pohyb dole.
     */
    public void posunHore() {
        if (this.smer != Smer.DOWN)
            this.smer = Smer.UP;
    }

    /**
     * Metóda posunVlavo nám zavola KeyEvent.VK_LEFT do manazera a Smer.LEFT z enumu smerov teda znamena posuň doľava.
     * Samozrejme pokial nie je pohyb doprava.
     */
    public void posunVlavo() {
        if (this.smer != Smer.RIGHT)
            this.smer = Smer.LEFT;
    }

    /**
     * Metóda posunVpravo nám zavola KeyEvent.VK_RIGHT do manazera a Smer.RIGHT z enumu smerov teda znamena posuň vpravo.
     * Samozrejme pokial nie je pohyb doľava.
     */
    public void posunVpravo() {
        if (this.smer != Smer.LEFT)
            this.smer = Smer.RIGHT;
    }

    /**
     * Metóda vypisScore vypise skóre do konzole.
     */
    private void vypisScore() {
        System.out.println ("Skóre: " + this.score);
    }


    
  


  }
