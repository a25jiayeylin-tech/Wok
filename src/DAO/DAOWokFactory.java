package DAO;


/**
 * Clase Factory encargada de crear instancias de DAOWok.
 * Permite elegir el tipo de almacenamiento: fichero o base de datos.
 */
public class DAOWokFactory {
    /**
     * Devuelve una implementación de DAOWok según el tipo indicado.
     *
     */
    public static DAOWok getDAO(TipusDAO tipus) {

        switch (tipus) {

            case FILE:
                return new DAOWokFile();

            case BBDD:
                return new DAOWokBBDD();

            case HYBRID:
                DAOWok bbdd = new DAOWokBBDD();
                DAOWok file = new DAOWokFile();

                return  new DAOWokHybrid(bbdd, file);

            default:
                throw new IllegalArgumentException("Tipus de DAO no suportat");
        }
    }
}
