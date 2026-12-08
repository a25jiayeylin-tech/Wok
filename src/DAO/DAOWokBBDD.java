package DAO;

import model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Implementación del DAO para gestionar Woks en base de datos.
 * Permite guardar, listar, preparar y consultar Woks.
 */

public class DAOWokBBDD implements DAOWok {

    Connection conn = DBConnection.getInstance().getConnection();

    /**
     * Obtiene todos los Woks pendientes de preparación.
     *
     */
    @Override
    public Queue<Wok> getPendents() {

        Queue<Wok> pendents = new LinkedList<>();

        String sql = "SELECT id, preu FROM wok WHERE preparat = false ORDER BY id ASC";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                int id = rs.getInt("id");
                float preu = rs.getFloat("preu");

                Wok w = new Wok(null, new ArrayList<>(), null);
                w.setId(id);
                w.setPreu(preu);

                pendents.add(w);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error en obtenir woks pendents", e);
        }

        return pendents;
    }

    /**
     * Obtiene todos los Woks ya preparados.
     *
     */
    @Override
    public ArrayList<Wok> getPreparats() {

        ArrayList<Wok> preparats = new ArrayList<>();

        String sql = "SELECT id, preu FROM wok WHERE preparat = true";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                int id = rs.getInt("id");
                float preu = rs.getFloat("preu");

                Wok w = new Wok(null, new ArrayList<>(), null);
                w.setId(id);
                w.setPreu(preu);

                preparats.add(w);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error obtenint preparats", e);
        }

        return preparats;
    }


    // guardar los woks
    /**
     * Guarda un nuevo Wok en la base de datos.
     *
     */
    @Override
    public void guardar(Wok w) {

        String sql = "INSERT INTO wok (id, preu, preparat) VALUES (?, ?, false)";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, w.getId());
            ps.setFloat(2, w.getPreu());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error guardant wok", e);
        }
    }

    // preparar los woks
    /**
     * Marca el siguiente Wok como preparado (FIFO).
     *
     */
    @Override
    public Wok preparar() throws WokNoDisponibleException {

        String select = "SELECT id, preu FROM wok WHERE preparat = false ORDER BY id ASC LIMIT 1";
        String update = "UPDATE wok SET preparat = true WHERE id = ?";

        try {
            PreparedStatement ps = conn.prepareStatement(select);
            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                throw new WokNoDisponibleException("No hay woks pendientes");
            }
            int id = rs.getInt("id");
            float preu = rs.getFloat("preu");

            // marcar como preparado
            PreparedStatement updatePs = conn.prepareStatement(update);
            updatePs.setInt(1, id);
            updatePs.executeUpdate();

            Wok w = new Wok(null, new ArrayList<>(), null);
            w.setId(id);
            w.setPreu(preu);

            return w;

        } catch (SQLException e) {
            throw new RuntimeException("Error preparant wok", e);
        }
    }

    // el total ordenado
    /**
     * Obtiene todos los Woks ordenados por precio ascendente.
     *
     */
    @Override
    public ArrayList<Wok> getTotalOrdenat() {

        ArrayList<Wok> total = new ArrayList<>();

        String sql = "SELECT id, preu FROM wok ORDER BY preu ASC";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                int id = rs.getInt("id");
                float preu = rs.getFloat("preu");

                Wok w = new Wok(null, new ArrayList<>(), null);
                w.setId(id);
                w.setPreu(preu);

                total.add(w);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error ordenant woks", e);
        }

        return total;
    }
}
