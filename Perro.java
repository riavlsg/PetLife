package petLife;

public class Perro extends Mascota {
    public Perro() {
        super();
    }

    public Perro(String nombre, int edad, int energia, int hambre, int felicidad, boolean necesidadUnica) {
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
            System.out.println("¡Jugaste a la pelota con " + getNombre() + "!");
            setEnergia(getEnergia() - 20);
            setHambre(getHambre() + 10);
            setFelicidad(getFelicidad() + 30);
        }
        estadoMascota();
    }
}