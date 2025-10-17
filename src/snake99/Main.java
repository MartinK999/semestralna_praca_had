/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package snake99;

/**
 * Trieda Main nam zaručí spustenie hry.
 * Atributmi manazer a game si spravíme inštancie k týmto triedam.
 * 
 * @author (Martin Krištof) 
 * @version (11.12.2019)
 */
public class Main {
    private static Manazer manazer;
    private static Game game;


    /**
     * Metóda main(String[] args) vytvorí nového manažéra a hru.
     * Zadefinuje nech manazer spravuje našu hru. 
     * Spúšťa hru.
     */
    public static void main(String[] args) {
        manazer = new Manazer();
        game = new Game(manazer);
        manazer.spravujObjekt(game);
    }
}

