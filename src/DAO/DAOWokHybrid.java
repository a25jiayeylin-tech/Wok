package DAO;

import model.Wok;
import model.WokNoDisponibleException;

import java.util.ArrayList;
import java.util.Queue;

/**
 * DAO HÍBRIDO:
 * - Usa BBDD como sistema principal
 * - Usa fichero como backup
 * - Replica todas las operaciones en ambos
 * - Permite recuperación automática si uno falla
 */
public class DAOWokHybrid implements DAOWok {

    private DAOWok bbdd;
    private DAOWok file;

    private boolean bbddActiva = true;

    public DAOWokHybrid(DAOWok bbdd, DAOWok file) {
        this.bbdd = bbdd;
        this.file = file;
    }

    /**
     * Guarda el wok en BBDD y fichero (replicación)
     */
    @Override
    public void guardar(Wok w) {

        try {
            bbdd.guardar(w);   // sistema principal
            file.guardar(w);   // backup
            bbddActiva = true;

        } catch (Exception e) {
            System.err.println ("BBDD caída");
            bbddActiva = false;

            // fallback
            file.guardar(w);
        }
    }

    /**
     * Obtener woks pendientes
     */
    @Override
    public Queue<Wok> getPendents() {

        try {
            bbddActiva = true;
            return bbdd.getPendents();

        } catch (Exception e) {
            bbddActiva = false;
            return file.getPendents();
        }
    }

    /**
     * Obtener woks preparados
     */
    @Override
    public ArrayList<Wok> getPreparats() {

        try {
            return bbdd.getPreparats();

        } catch (Exception e) {
            return file.getPreparats();
        }
    }

    /**
     * Preparar el wok más antiguo (FIFO)
     */
    @Override
    public Wok preparar() throws WokNoDisponibleException {

        try {
            Wok w = bbdd.preparar();

            if (w != null) {
                file.preparar(); // sincroniza estado
            }

            return w;

        } catch (Exception e) {
            return file.preparar();
        }
    }

    /**
     * Total ordenado por precio
     */
    @Override
    public ArrayList<Wok> getTotalOrdenat() {

        try {
            return bbdd.getTotalOrdenat();

        } catch (Exception e) {
            return file.getTotalOrdenat();
        }
    }

    // SINCRONIZACIÓN

    /**
     * Cuando la BBDD vuelve a estar activa,
     * sincroniza datos desde fichero a BBDD
     */
    public void sincronizar() {

        try {
            // probar conexión
            bbdd.getPendents();

            if (!bbddActiva) {

                // 🔥 restaurar pendientes
                for (Wok w : file.getPendents()) {
                    bbdd.guardar(w);
                }

                // 🔥 restaurar preparados
                for (Wok w : file.getPreparats()) {
                    bbdd.guardar(w);
                }

                bbddActiva = true;
            }

        } catch (Exception e) {
            bbddActiva = false;
        }
    }
}
