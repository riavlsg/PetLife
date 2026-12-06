package petLife;

public class Perro extends Mascota {

	public Perro(String nombre, int edad, int energia, int hambre, int felicidad) {
		super(nombre, edad, energia, hambre, felicidad);
	}
	public Perro() {
	}
	
	@Override
	public void jugar() {
		if(getEnergia() < 50 || getEnergia() == 0) {
			System.out.println(getNombre() + " está muy cansado ahora y no puede jugar. ¡Déjalo descansar!");
			setEnergia(getEnergia());
		}
		else {
			System.out.println("Jugaste a la pelota con " + getNombre());
			setEnergia(getEnergia() - 50);
			if (getFelicidad() == 100) {
				setFelicidad(100);
			}
			else {
				setFelicidad(getFelicidad() + 50);
			}
		}
		estadoMascota();
	}
	@Override
	public void alimentar() {
		System.out.println("Serviste croquetas a " + getNombre());
		setHambre(getHambre() - 50);
		System.out.println("Felicidad: " + getFelicidad() + "\nEnergía: " + getEnergia() + "\nHambre: " + getHambre());
	}
}