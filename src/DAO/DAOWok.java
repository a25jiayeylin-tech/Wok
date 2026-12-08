package DAO;


import model.Wok;
import model.WokNoDisponibleException;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Queue;
/**
 * Interfaz DAO para gestionar los Woks.
 * Define las operaciones básicas de acceso a datos independientemente
 * del tipo de almacenamiento (fichero o base de datos).
 */
public interface DAOWok {

    /**
     * Guarda un nuevo Wok en el sistema.
     */
    public void guardar(Wok w);

    /**
     * Devuelve los Woks pendientes de preparación.
     * Se mantiene el orden FIFO (primero en entrar, primero en salir).
     */
    public Queue<Wok> getPendents();

    /**
     * Devuelve los Woks que ya han sido preparados.
     */
    public ArrayList<Wok> getPreparats();

    /**
     * Prepara el siguiente Wok pendiente.
     * Lo elimina de pendientes y lo mueve a preparados.
     */
    public Wok preparar() throws WokNoDisponibleException;

    /**
     * Devuelve todos los Woks (pendientes + preparados)
     * ordenados por precio de menor a mayor.
     */
    public ArrayList<Wok> getTotalOrdenat();

}
