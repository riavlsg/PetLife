package petLife;

public class Perro extends Mascota {
    public Perro() {
        super();
    }

    public Perro(String nombre, int edad, int energia, int hambre, int felicidad) {
        super(nombre, edad, energia, hambre, felicidad);
    }

    @Override
    public void jugar() {
        if (getEnergia() < 20) {
            System.out.println(getNombre() + " está muy cansado para jugar. ¡Déjalo descansar!");
        } else {
            System.out.println("¡Jugaste a la pelota con " + getNombre() + "!");
            setEnergia(getEnergia() - 20);
            setHambre(getHambre() + 10);
            setFelicidad(getFelicidad() + 30);
        }
        estadoMascota();
    }
}
