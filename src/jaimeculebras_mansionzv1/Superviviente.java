package jaimeculebras_mansionzv1;

public class Superviviente {
    int Maximo_vida;
    int Vida;
    int Puntos_Ataque;
    boolean Botiquin;
    int Num_Armas;
    int Num_Protecciones;

    public Superviviente() {
        this.Maximo_vida = 20;
        this.Vida = this.Maximo_vida;
        this.Puntos_Ataque = 4;
        this.Botiquin = false;
        this.Num_Armas = 0;
        this.Num_Protecciones = 0;
    }

    @Override
    public String toString() {
        return "PV:" + Vida + "#MAX(" + Maximo_vida + "); ARMAS:" + Num_Armas + "; PROTECCIÓN:" + Num_Protecciones;
    }
    
    void curarse() {
        Botiquin = false;
        Vida += 4;
        if (Vida > Maximo_vida) {
            Vida = 20;
        }
    }
}
