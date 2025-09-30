package jaimeculebras_mansionzv1;

import java.util.ArrayList;

public class Habitacion {
    int numHabitacion;
    int numIntentos;
    ArrayList<Zombie> zombies = new ArrayList();

    public Habitacion(int numHabitacion) {
        this.numHabitacion = numHabitacion;
        this.numIntentos = 0;
        zombies.add(new Zombie(numHabitacion));
    }
    
    void buscarHabitacion(Superviviente superviviente) {
            int num = (int) (Math.random() * 100 + 1);
            System.out.println(num);
            
            if (num < 75) {
                
            } else if (num >= 76 && num <= 90) {
                superviviente.Botiquin = true;
                System.out.println("Botiquin");
            } else if (num >= 91 && num <= 95 ) {
                superviviente.Num_Protecciones += 1;
                System.out.println("Proteccion");
            } else {
                superviviente.Puntos_Ataque += 1;
                System.out.println("Ataque");
            }
    }
    
    void generarZombies(int num) {
        for (int i = 0; i < num; i++) {
            zombies.add(new Zombie(numHabitacion));
        }
    }
    
    
}
