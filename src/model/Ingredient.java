package model;

public class Ingredient {
    private String desc;
    private float preu;

    public Ingredient(String desc, float preu){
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
