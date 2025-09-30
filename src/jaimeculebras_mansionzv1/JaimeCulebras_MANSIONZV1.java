package jaimeculebras_mansionzv1;

import java.util.Scanner;

public class JaimeCulebras_MANSIONZV1 {

    public static void main(String[] args) {
        int opcionDificultad;
        int numHabitaciones = 0;
        
        Superviviente superviviente = new Superviviente();
        
        System.out.println(superviviente);
        
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Bienvenidos a la mansión zombie. Elige dificultad:");
        System.out.println("1. Fácil (5 habitaciones)");
        System.out.println("2. Difícil (10 habitaciones)");
        
        //Selección de la dificultad
        do {            
            System.out.println("> Opción:");
            opcionDificultad = sc.nextInt();
            
            switch (opcionDificultad) {
                case 1:
                    System.out.println("Fácil");
                    numHabitaciones = 5;
                    break;
                case 2:
                    System.out.println("Difícil");
                    numHabitaciones = 10;
                    break;
                default:
                    System.out.println("Introduce una opción válida (1 o 2)");
                    break;
            }
            
        } while (opcionDificultad != 1 && opcionDificultad != 2);
        
        //Bucle del juego
        for (int i = 1; i <= numHabitaciones; i++) {
            Habitacion habitacion = new Habitacion(i);
            
            do {     
                int opcion;
                
                System.out.println(superviviente);
                System.out.println("La habitación contiene" + habitacion.zombies.size());
                
                if (habitacion.zombies.isEmpty() == false) {
                    System.out.println("1. Combatir contra zombie");
                    opcion = sc.nextInt();
                }
            } while (true);
        }
        
        
    }//main
    
}//class
