package petLife;

public class Perro extends Mascota {

	public Perro(String nombre, int edad, int energia, int hambre, int felicidad) {
		super(nombre, edad, energia, hambre, felicidad);
	}
	public Perro() {
	}
	
	@Override
	public void jugar() {
		System.out.println("Jugaste a la pelota con " + getNombre());
		setFelicidad(getFelicidad() + 50);
		setEnergia(getEnergia() - 50);
	}
	@Override
	public void alimentar() {
		System.out.println("Serviste croquetas a " + getNombre());
		setHambre(getHambre() - 50);
	}
}
