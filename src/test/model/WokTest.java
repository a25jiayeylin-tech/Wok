package test.model;

import model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
/**
 * Clase de pruebas unitarias para comprobar el funcionamiento del sistema de Woks.
 * Se testean operaciones básicas como preparar woks y cálculo de precio.
 */
class WokTest {

    private LLista llista;
    /**
     * Inicializa el sistema antes de cada test.
     * Crea una lista con datos de prueba.
     */
    @BeforeEach
    void setUp() {
        llista = inicialitzarSistema();
    }


    /**
     * Comprueba que al preparar un Wok:
     * - Se respeta el orden FIFO (el primero en entrar es el primero en salir)
     * - Se añade correctamente a la lista de preparados
     */
    @Test
    void prepararWok() {

        // prepare
        Wok primer = llista.getPendents().peek();

        // act
        Wok resultat = llista.preparar();

        // assert
        assertEquals(primer, resultat); // FIFO
        assertEquals(1, llista.getPreparats().size());
    }

    /**
     * Comprueba que si no hay Woks pendientes:
     * el sistema no falla y devuelve null.
     */
    @Test
    void prepararSensePendents() {

        // prepare
        LLista buida = new LLista();

        // act
        Wok resultat = buida.preparar();

        // assert
        assertNull(resultat);
    }

    /**
     * Comprueba que el cálculo del precio del Wok es correcto.
     * Fórmula: base + ingredientes + salsa
     */
    @Test
    void calcularPreu() {

        // prepare
        Base base = new Base("Arròs", 4.0f, "Gran");

        ArrayList<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("Pollastre", 2.0f));

        Salsa salsa = new Salsa("Soja", 1.0f);

        // act
        Wok wok = new Wok(base, ingredients, salsa);

        // assert → 4 + 1 + 2 + 1 = 8
        assertEquals(8.0f, wok.getPreu(), 0.01);
    }

    /**
     * Se crea 2 datos iniciales para los tests.
     * Genera una lista con 2 Woks ya añadidos.
     */
    private LLista inicialitzarSistema() {

        LLista llista = new LLista();

        Base base = new Base("Arròs", 4.0f, "Gran");

        ArrayList<Ingredient> ing = new ArrayList<>();
        ing.add(new Ingredient("Pollastre", 2.0f));

        Salsa salsa = new Salsa("Soja", 1.0f);

        Wok w1 = new Wok(base, ing, salsa);
        Wok w2 = new Wok(base, ing, salsa);

        llista.guardar(w1);
        llista.guardar(w2);

        return llista;
    }
}
