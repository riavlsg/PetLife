package petLife;

public class Guacamaya extends Mascota {
    public Guacamaya() {
        super();
    }

    public Guacamaya(String nombre, int edad, int energia, int hambre, int felicidad) {
        super(nombre, edad, energia, hambre, felicidad);
    }
    
    @Override
    public void jugar() {
        if (getEnergia() < 20) {
            System.out.println(getNombre() + " está muy cansado para jugar. ¡Déjalo descansar!");
        } else {
            System.out.println("Le pusiste un Sudoku a " + getNombre() + "!");
            setEnergia(getEnergia() - 20);
            setHambre(getHambre() + 10);
            setFelicidad(getFelicidad() + 30);
        }
        estadoMascota();
    }
}
