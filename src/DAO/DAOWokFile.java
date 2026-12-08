package DAO;

import model.Wok;
import model.WokNoDisponibleException;

import java.io.*;
import java.util.*;

/**
 * Implementación del DAO de Wok utilizando ficheros.
 * Simula una base de datos mediante dos archivos:
 * - pendents.txt = pedidos pendientes (FIFO)
 * - preparats.txt = pedidos ya preparados
 */
public class DAOWokFile implements DAOWok {

    /**
     * Ficheros del sistema
     */

    private File f_pendents = new File("pendents.txt");
    private File f_preparats = new File("preparats.txt");


    /**
     * Obtiene todos los Woks pendientes desde el fichero.
     *
     */
    @Override
    public Queue<Wok> getPendents() {

        Queue<Wok> pendents = new LinkedList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(f_pendents))) {

            String line;

            while ((line = br.readLine()) != null) {
                pendents.add(Wok.fromCSV(line));
            }

        } catch (IOException e) {
            return pendents;
        }

        return pendents;
    }

    /**
     * Obtiene todos los Woks preparados desde el fichero.
     *
     */
    @Override
    public ArrayList<Wok> getPreparats() {

        ArrayList<Wok> preparats = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(f_preparats))) {

            String line;

            while ((line = br.readLine()) != null) {
                preparats.add(Wok.fromCSV(line));
            }

        } catch (IOException e) {
            return preparats;
        }

        return preparats;
    }

    /**
     * Guarda un nuevo Wok en la lista de pendientes.
     *
     */
    @Override
    public void guardar(Wok w) {

        Queue<Wok> pendents = getPendents();
        pendents.add(w);

        guardarPendents(new ArrayList<>(pendents));
    }

    // Preparar el wok por orden
    /**
     * Prepara el siguiente Wok (FIFO).
     * Lo elimina de pendientes y lo añade a preparados.
     */
    @Override
    public Wok preparar() throws WokNoDisponibleException {

        Queue<Wok> pendents = getPendents();
        ArrayList<Wok> preparats = getPreparats();

        if (pendents.isEmpty()){
            throw new WokNoDisponibleException("No hi ha woks pendents");
        }

        Wok w = pendents.poll(); // FIFO

        preparats.add(w);

        guardarPendents(new ArrayList<>(pendents));
        guardarPreparats(preparats);

        return w;
    }

    /**
     * Devuelve todos los Woks (pendientes + preparados)
     * ordenados por precio ascendente.
     */
    @Override
    public ArrayList<Wok> getTotalOrdenat() {

        ArrayList<Wok> total = new ArrayList<>();

        total.addAll(getPendents());
        total.addAll(getPreparats());

        total.sort(Comparator.comparingDouble(Wok::getPreu));

        return total;
    }

    /**
     * Guarda la lista de pendientes en el fichero.
     *
     */
    private void guardarPendents(List<Wok> lista) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(f_pendents))) {

            for (Wok w : lista) {
                bw.write(w.toCSV());
                bw.newLine();
            }

        } catch (IOException e) {
            throw new RuntimeException("Error guardant pendents", e);
        }
    }

    /**
     * Guarda la lista de preparados en el fichero.
     *
     */
    private void guardarPreparats(List<Wok> lista) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(f_preparats))) {

            for (Wok w : lista) {
                bw.write(w.toCSV());
                bw.newLine();
            }

        } catch (IOException e) {
            throw new RuntimeException("Error guardant preparats", e);
        }
    }

}