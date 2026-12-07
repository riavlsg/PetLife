package petLife;

public class Gato extends Mascota {
    public Gato() {
        super();
    }

    public Gato(String nombre, int edad, int energia, int hambre, int felicidad) {
        super(nombre, edad, energia, hambre, felicidad);
    }
    
    @Override
    public void jugar() {
        if (getEnergia() < 20) {
            System.out.println(getNombre() + " está muy cansado para jugar. ¡Déjalo descansar!");
        } else {
            System.out.println("¡Le tiraste una bola de estambre a " + getNombre() + "!");
            setEnergia(getEnergia() - 20);
            setHambre(getHambre() + 10);
            setFelicidad(getFelicidad() + 30);
        }
        estadoMascota();
    }
}
