package model;

import java.util.ArrayList;

public class Wok {
    private static int contador =0;
    private int id;

    private Base base;
    private ArrayList<Ingredient> ingredinets;
    private Salsa salsa;
    private float preu;

    /**
     * Crea un nuevo Wok con base, ingredientes y salsa.
     * El ID se genera automáticamente.
     */
    public Wok(Base base, ArrayList<Ingredient> ingredients, Salsa salsa){
        this.id = contador++;
        this.base = base;
        this.ingredinets = ingredients;
        this.salsa = salsa;
        calcularPreu();

    }
    /**
     * Devuelve el ID único del Wok.
     */
    public int getId(){return id;}

    /**
     * Devuelve la base del Wok.
     */
    public Base getBase(){
        return this.base;
    }

    /**
     * Devuelve la lista de ingredientes.
     */
    public ArrayList<Ingredient> getIngredients(){
        return this.ingredinets;
    }

    /**
     * Devuelve la salsa del Wok.
     */
    public Salsa getSalsa(){
        return this.salsa;
    }

    /**
     * Devuelve el precio total del Wok.
     */
    public float getPreu(){
        return this.preu;
    }

    /**
     * Calcula el precio total del Wok.
     * Suma base + tamaño + ingredientes + salsa.
     */
    private void calcularPreu() {
        if (base == null || salsa == null) return;

        float preu = this.base.getPreu();
        preu += this.base.getMida().equals("Gran")?1:0;
        for(Ingredient ing : this.ingredinets){
            preu += ing.getPreu();
        }
        preu += this.salsa.getPreu();
        this.preu = preu;
    }


    public void setId(int id) {
        this.id = id;
    }

    public void setPreu(float preu) {
        this.preu = preu;
    }

    /**
     * Convierte el Wok a formato CSV para guardarlo en archivo.
     */
    public String toCSV() {
        return id + ";" + preu;
    }

    /**
     * Crea un Wok desde una línea CSV.
     * Esta es una versión simplificada que no reconstruye todos los datos, solo
     * el id y el precio, no usa base ni ingredientes
     */
    public static Wok fromCSV(String line) {
        String[] parts = line.split(";");
        int id = Integer.parseInt(parts[0]);
        float preu = Float.parseFloat(parts[1]);


        Wok w = new Wok(null, new ArrayList<>(), null);
        w.id = id;
        w.preu = preu;

        return w;
    }
    /**
     * Representación en texto del Wok.
     */
    @Override
    public String toString() {
        return "Wok ID: " + id + " | Preu: " + preu + "€";
    }
}

