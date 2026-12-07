package model;

public class Personaje {
    private String nombre;
    private int nivel;
    private int puntaje; 

    public Personaje(String nombre, int nivel , int puntaje ){
        this.nombre = nombre;
        this.nivel = nivel;
        this.puntaje = puntaje; 
    }

    public String getnombre(){
        return nombre;
    }

    public int getnivel(){
        return nivel;
    }

    public int getpuntaje(){
        return  puntaje;
    }

    public void setnombre (String  nombre){
        this.nombre = nombre ;
    }

    public void setnivel (int nivel){
        this.nivel = nivel;
    }

    public void setpuntaje  (int puntaje ){
        this.puntaje = puntaje  ;
    }
    
    
}
