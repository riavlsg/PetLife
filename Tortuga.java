package petLife;

public class Tortuga extends Mascota {
    public Tortuga() {
        super();
    }

    public Tortuga(String nombre, int edad, int energia, int hambre, int felicidad, boolean necesidadUnica) {
        super(nombre, edad, energia, hambre, felicidad, necesidadUnica);
    }
    @Override
    public void jugar() {
        if (getEnergia() < 20) {
            System.out.println(getNombre() + " está muy cansado para jugar. ¡Déjalo descansar!");
        } 
        else if (getHambre() >= 70)
        {
        	System.out.println(getNombre() + " está demasiado hambriento para jugar. Dale de comer.");
        }
        else {
            System.out.println("Le cepillaste el caparazón a " + getNombre() + "!");
            setEnergia(getEnergia() - 20);
            setHambre(getHambre() + 10);
            setFelicidad(getFelicidad() + 30);
        }
        estadoMascota();
    }
}