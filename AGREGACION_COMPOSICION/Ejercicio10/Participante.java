package Ejercicio10;

class Participante extends Persona {
    private int nroTicket;

    public Participante(String nombre, String apellido, int edad, String ci, int nroTicket) {
        super(nombre, apellido, edad, ci);
        this.nroTicket = nroTicket;
    }

    public int getNroTicket() { return nroTicket; }

    @Override
    public String toString() {
        return super.toString() + " - Ticket #" + nroTicket;
    }
}