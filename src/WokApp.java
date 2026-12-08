import DAO.DAOWok;
import DAO.DAOWokFactory;
import DAO.TipusDAO;
import model.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class WokApp {
    static Scanner scan = new Scanner(System.in);
    static String[] basesDesc = {"Fideus Cruixents", "Tallarines d'arròs",
            "Fideus d'arròs","Fins d'arròs","Arròs Gesami","Arròs Integral","Verdures Variades","Udon","croquetes"};
    static float[] basePreus = {4.10f,4.10f,4.10f,4.10f,4.10f,4.10f,4.10f,4.10f,5.5f};
    static boolean[] baseMida = {true,true,true,true,true,true,true,false,false};
    static String[] salses = {"Soja", "Ostres", "Agredolça", "Teriyaki", "Picant"};
    static float[] preusIngredients = {1.50f, 2.00f, 1.80f, 2.50f, 3.00f, 2.20f, 1.70f, 2.80f, 1.60f};
    static String[] ingredientsDesc = {"Pollastre", "Vedella", "Gambes", "Tofu", "Ou", "Xampinyons", "Ceba", "Pebrot", "Pastanaga"};


    static DAOWok daoWok;

    /**
     * Punt d'entrada de l'aplicació.
     * Inicialitza el sistema i mostra el menú principal.
     */
    public static void main(String[] args) {

        int opcio;

        System.out.println("\n--- WOK INICI---");
        System.out.println("1. BBDD");
        System.out.println("2. Fitxers");
        System.out.println("3. Hybrid");

        opcio = llegirInt(scan,"Opció: ",1,3);

        if(opcio == 1) {
            daoWok = DAOWokFactory.getDAO(TipusDAO.BBDD);
        }else if (opcio == 2) {
            daoWok = DAOWokFactory.getDAO(TipusDAO.FILE);
        }else{
            daoWok = DAOWokFactory.getDAO(TipusDAO.HYBRID);
        }

        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Crear Wok");
            System.out.println("2. Llistar Woks Pendents");
            System.out.println("3. Llistar Woks Preparats");
            System.out.println("4. Llistar Total (Ordenat per preu)");
            System.out.println("5. Preparar Wok");
            System.out.println("0. Sortir");

            opcio = llegirInt(scan, "Opció:", 0, 5);

            switch (opcio) {
                case 1:
                    crearWok();
                    break;

                case 2:
                    mostrarPendents();
                    break;

                case 3:
                    mostrarPreparats();
                    break;

                case 4:
                    mostrarTotalsOrdenats();
                    break;

                case 5:
                    preparar();
            }

        } while (opcio != 0);

    }

    // Crear Wok
    /**
     * Crea un nou Wok a partir de les dades introduïdes per l'usuari
     * i l'afegeix a la llista de pendents mitjançant el DAO.
     */
    private static void crearWok(){
        Base base;
        Salsa salsa;
        double preu;
        ArrayList<Ingredient> ingredients;
        base = escollirBase();
        ingredients = escollirIngredients();
        salsa = escollirSalsa();
        Wok wok = new Wok(base,ingredients,salsa);
        daoWok.guardar(wok);
        mostrarResumComanda(wok);
    }

    // Pendientes
    /**
     * Mostra tots els Woks pendents de preparació.
     */
    private static void mostrarPendents() {
        System.out.println("\n--- WOKS PENDENTS ---");

        if (daoWok.getPendents().isEmpty()) {
            System.out.println("No hi ha pendents.");

        } else{
            for (Wok w : daoWok.getPendents()) {
                System.out.println(w);
            }
        }

    }

    // Preparados
    /**
     * Mostra tots els Woks ja preparats.
     */
    private static void mostrarPreparats() {
        System.out.println("\n--- WOKS PREPARATS ---");

        if (daoWok.getPreparats().isEmpty()) {
            System.out.println("No hi ha preparats.");

        } else {
            for (Wok w : daoWok.getPreparats()) {
                System.out.println(w);
            }
        }

    }

    // Ordenarlo por precio
    /**
     * Mostra tots els Woks (pendents + preparats) ordenats per preu ascendent.
     */
    private static void mostrarTotalsOrdenats() {
        System.out.println("\n--- TOTAL ORDENAT PER PREU ---");

        ArrayList<Wok> todos = daoWok.getTotalOrdenat();

        if (todos.isEmpty()) {
            System.out.println("No hi ha woks.");

        }else{
            todos.sort(Comparator.comparingDouble(Wok::getPreu));

            for (Wok w : todos) {
                System.out.println(w);
            }
        }
    }

    //Preparar Wok
    /**
     * Prepara el següent Wok de la cua (FIFO) i el mou a la llista de preparats.
     */
    private static void preparar() {

        try{
            Wok w = daoWok.preparar();

            System.out.println("Wok preparat: " + w);
        }catch(WokNoDisponibleException e){
            System.out.println(e.getMessage());
        }

    }

    //Resumen final
    /**
     * Mostra el resum complet de la comanda creada.
     *
     * @param wok Wok creat
     */
    private static void mostrarResumComanda(Wok wok) {
        System.out.println("\nResum de la comanda:");
        System.out.println("model.Base: " + wok.getBase().getDesc() + " - " + wok.getBase().getPreu() + "€");
        System.out.println("Mida: " + wok.getBase().getMida() + (wok.getBase().getMida()=="Gran"?" - 1.0€ ":"" ));
        System.out.println("Ingredients: ");
        for (Ingredient ing : wok.getIngredients()) {
            System.out.println(" - " + ing.getDesc() + " - " + ing.getPreu() + "€");
        }
        System.out.println("model.Salsa: " + wok.getSalsa().getDesc()+ " - " + wok.getSalsa().getPreu() + "€");
        System.out.println("Preu total: " + String.format("%.2f", wok.getPreu()) + "€");
    }

    //Precio Total a pagar
    /**
     * Calcula el precio total de un Wok según base, tamaño, ingredientes y salsa.
     *
     * @param base índice de la base seleccionada
     * @param mida tamaño del Wok (1 = pequeña, 2 = grande)
     * @param ingredients lista de ingredientes seleccionados
     * @param salsa índice de la salsa (no se usa en este cálculo actual)
     * @return precio total del Wok
     */
    private static double calcularPreu(int base, int mida, ArrayList<Integer> ingredients, int salsa) {
        double preu = basePreus[base];
        if (mida == 2) preu += 1.50;
        for (int ing : ingredients) {
            preu += preusIngredients[ing];
        }
        return preu;
    }
    // Salsas
    /**
     * Permite al usuario escoger una salsa del menú disponible.
     *
     * @return objeto Salsa seleccionado
     */
    private static Salsa escollirSalsa() {
        System.out.println("Salses disponibles:");
        for (int i = 0; i < salses.length; i++) {
            System.out.println((i + 1) + " - " + salses[i]);
        }
        int idSalsa =  llegirInt(scan, "Escolleix una salsa:", 1, salses.length) - 1;
        Salsa salsa = new Salsa(salses[idSalsa],0.0f);
        return salsa;
    }

    // Ingredientes del Wok
    /**
     * Permite al usuario seleccionar varios ingredientes para el Wok.
     * El usuario puede añadir tantos ingredientes como quiera.
     *
     * @return lista de ingredientes seleccionados
     */
    private static ArrayList<Ingredient> escollirIngredients() {
        ArrayList<Ingredient> ingredients = new ArrayList<>();
        System.out.println("Ingredients disponibles:");
        for (int i = 0; i < ingredientsDesc.length; i++) {
            System.out.println((i + 1) + " - " + ingredientsDesc[i] + " - " + preusIngredients[i] + "€");
        }
        int opcio;
        do {
            opcio = llegirInt(scan, "Escolleix un ingredient (0 per acabar):", 0, ingredientsDesc.length);
            if (opcio > 0) {
                Ingredient ing = new Ingredient(ingredientsDesc[opcio - 1],
                                                preusIngredients[opcio - 1]);
                ingredients.add(ing);
            }
        } while (opcio != 0);
        return ingredients;
    }

    // Mida del recipiente
    /**
     * Permite seleccionar el tamaño del Wok.
     *
     * @param base índice de la base seleccionada
     * @return tamaño seleccionado ("Petita" o "Gran")
     */
    private static String escollirMida(int base) {
        if (baseMida[base]) {
            System.out.println("Tria la mida del model.Wok:");
            System.out.println("1 - Petita");
            System.out.println("2 - Gran (+1.00€)");
            return llegirInt(scan, "Escolleix una mida:", 1, 2) == 1 ? "Petita": "Gran";
        } else {
            System.out.println("Aquesta base només pot anar amb la mida gran del model.Wok.");
            return "Gran";
        }
    }

    // Base
    /**
     * Permite al usuario seleccionar una base para el Wok.
     *
     * @return objeto Base seleccionado
     */
    private static Base escollirBase() {
        System.out.println("Bases disponibles:");
        for (int i = 0; i < basesDesc.length; i++) {
            System.out.printf("%2d %-20s %.2f€\n", (i + 1), basesDesc[i], (basePreus[i] + (baseMida[i]?0:1)));
        }
        int base = llegirInt(scan, "Escolleix una base:", 1, basesDesc.length) - 1;

        return new Base(basesDesc[base],basePreus[base],escollirMida(base));
    }

    // Validaciones
    /**
     * Lee un número entero del usuario validando que sea correcto.
     *
     * @param scanner entrada de datos
     * @param s mensaje que se muestra al usuario
     * @return número entero válido
     */
    public static int llegirInt(Scanner scanner, String s) {
        int numero;
        while(true){
            System.out.println(s);
            if(scanner.hasNextInt()){
                numero = scanner.nextInt();
                scanner.nextLine();
                return numero;
            }else{
                System.out.println("ERROR: Si us plau, introdueixi un número enter vàlid.");
                scanner.next();
            }
        }
    }

    /**
     * Lee un número entero dentro de un rango permitido.
     *
     * @param scanner entrada de datos
     * @param s mensaje mostrado al usuario
     * @param min valor mínimo permitido
     * @param max valor máximo permitido
     * @return número válido dentro del rango
     */
    public static int llegirInt(Scanner scanner, String s, int min, int max ) {
        int numero;
        while(true){
            numero = llegirInt(scanner,s);
            if (numero >= min && numero <= max){
                return numero;
            }else{
                System.out.println("ERROR: Si us plau, introdueixi un número entre " + min + " i " + max+".");
            }
        }
    }
}