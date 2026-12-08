
package model;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Comparator;

/**
 * Gestiona el flux de comandes del restaurant:
 * - Pendents (FIFO)
 * - Preparats (historial)
 */
public class LLista {

    private Queue<Wok> pendents;
    private ArrayList<Wok> preparats;

    public LLista() {
        pendents = new LinkedList<>();
        preparats = new ArrayList<>();
    }

    /**
     * Afegeix un wok a la cua de pendents
     */
    public void guardar(Wok w) {
        pendents.add(w);
    }

    /**
     * Prepara el primer wok (FIFO)
     * @return wok preparat o null si no hay pendientes
     */
    public Wok preparar() {
        if (pendents.isEmpty()) return null;

        Wok wok = pendents.poll(); // FIFO
        preparats.add(wok);

        return wok;
    }

    /**
     * Retorna còpia de pendents (protecció encapsulació)
     */
    public Queue<Wok> getPendents() {
        return new LinkedList<>(pendents);
    }

    /**
     * Retorna còpia de preparats
     */
    public ArrayList<Wok> getPreparats() {
        return new ArrayList<>(preparats);
    }

    /**
     * Retorna tots els woks ordenats per preu
     */
    public ArrayList<Wok> getTotalOrdenat() {
        ArrayList<Wok> total = new ArrayList<>();

        total.addAll(pendents);
        total.addAll(preparats);

        total.sort(Comparator.comparingDouble(Wok::getPreu));

        return total;
    }
}