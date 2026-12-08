package model;

public class Salsa {
    private String desc;
    private float  preu;

    public Salsa(String desc, float preu){
        this.desc = desc;
        this.preu = preu;
    }

    public float getPreu(){
        return this.preu;
    }

    public String getDesc(){
        return this.desc;
    }
}