package model;

public class Base {
    private String desc;
    private float preu;
    private String mida;

    public Base (String desc, float preu, String mida){
        this.desc = desc;
        this.preu = preu;
        this.mida = mida;
    }

    public float getPreu(){
        return this.preu;
    }

    public String getDesc(){
        return this.desc;
    }

    public String getMida(){
        return this.mida;
    }
}
