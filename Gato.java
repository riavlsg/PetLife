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
        }
        else if (getEnergia() > 20 && getEnergia() < 60) {
        	System.out.println("¡Le tiraste una bola de estambre a " + getNombre() + "!");
            setEnergia(getEnergia() - 20);
            setHambre(getHambre() + 10);
            setFelicidad(getFelicidad() + 30);
        }
        else {
        	System.out.println("¡" + getNombre() + " está usando su rascador!");
            setEnergia(getEnergia() - 20);
            setHambre(getHambre() + 10);
            setFelicidad(getFelicidad() + 30);
        }
        estadoMascota();
    }
}