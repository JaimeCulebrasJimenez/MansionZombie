
package jaimeculebras_mansionzv1;

public class Zombie {
    int Vida;
    int Puntos_Ataque;

    public Zombie(int Habitacion) {
        this.Vida = (int) ((Math.random()* 2) + 2 + (Habitacion - 1));
        this.Puntos_Ataque = (int) ((Math.random()* 2) + 2 + (Habitacion - 1));
    }

    @Override
    public String toString() {
        return "Zombie{" + "Vida=" + Vida + ", Puntos_Ataque=" + Puntos_Ataque + '}';
    }
    
    
}
