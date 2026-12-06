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
	@Override
	public void dormir() {
		System.out.println("Pusiste en la cama a " + getNombre());
		setFelicidad(getFelicidad() - 10);
		setEnergia(getEnergia() + 75);
		if(getEnergia() > 100)
			setEnergia(100);
	}
}
