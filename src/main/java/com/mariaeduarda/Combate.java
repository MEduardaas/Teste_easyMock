package com.mariaeduarda;

public class Combate {
    private Atacante atacante;
    private Defensor defensor;
    private Magia magia;

    public Combate(Atacante atacante, Defensor defensor, Magia magia) {
        this.atacante = atacante;
        this.defensor = defensor;
        this.magia = magia;
    }
    public int realizarAtaque() {
        int dano = atacante.atacar();
        return defensor.defender(dano);
    }
    public String usarMagia(String tipo) {
        return magia.lancarMagia(tipo);
    }
    public int defesaInvalida() {
        return defensor.defender(-10);
    }
    public int variosAtaques(){
        int totalDano = 0;
        for (int i = 0; i < 3; i++) {
            int dano = atacante.atacar();
            totalDano += defensor.defender(dano);
        }
        return totalDano;
    }
}
