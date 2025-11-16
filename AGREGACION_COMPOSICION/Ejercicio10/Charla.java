package Ejercicio10;
import java.util.ArrayList;
import java.util.List;
class Charla {
    private String lugar;
    private String nombreCharla;
    private int hp;
    private Speaker speaker;
    private List<Participante> participantes;

    public Charla(String lugar, String nombreCharla, int hp, Speaker speaker) {
        this.lugar = lugar;
        this.nombreCharla = nombreCharla;
        this.hp = hp;
        this.speaker = speaker;
        this.participantes = new ArrayList<>();
    }

    public void agregarParticipante(Participante participante) {
        if (!participantes.contains(participante)) {
            participantes.add(participante);
        }
    }

    public void removerParticipante(Participante participante) {
        participantes.remove(participante);
    }

    public String getLugar() { return lugar; }
    public String getNombreCharla() { return nombreCharla; }
    public int getHp() { return hp; }
    public Speaker getSpeaker() { return speaker; }
    public List<Participante> getParticipantes() { return participantes; }

    public int getCantidadParticipantes() {
        return participantes.size();
    }

    @Override
    public String toString() {
        return "Charla: " + nombreCharla +
                "\n  Lugar: " + lugar +
                "\n  Duración: " + hp + " horas" +
                "\n  Speaker: " + speaker.getNombreCompleto() +
                "\n  Participantes: " + participantes.size();
    }
}