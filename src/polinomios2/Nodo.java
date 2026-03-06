package Polinomios2;

public class Nodo {
    //atributos
    private int Coe, Exp;
    private Nodo liga;

    //constructor
    public Nodo(int coe, int exp) {
        Coe = coe;
        Exp = exp;
        this.liga = null;
    }

    //getter y setter


    public int getCoe() {
        return Coe;
    }

    public void setCoe(int coe) {
        Coe = coe;
    }

    public int getExp() {
        return Exp;
    }

    public void setExp(int exp) {
        Exp = exp;
    }

    public Nodo getLiga() {
        return liga;
    }

    public void setLiga(Nodo liga) {
        this.liga = liga;
    }
}

//no se hace nada mas
