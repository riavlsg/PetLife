package petLife;

public class Mascota {
	private String nombre;
	private int edad;
	private int energia = 100;
	private int hambre = 50;
	private int felicidad = 0;
	
	public Mascota() {
	}	
	public Mascota(String nombre, int edad, int energia, int hambre, int felicidad) {
		super();
		this.nombre = nombre;
		this.edad = edad;
		this.energia = energia;
		this.hambre = hambre;
		this.felicidad = felicidad;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getEdad() {
		return edad;
	}
	public void setEdad(int edad) {
		this.edad = edad;
	}
	public int getEnergia() {
		return energia;
	}
	public void setEnergia(int energia) {
		this.energia = energia;
	}
	public int getHambre() {
		return hambre;
	}
	public void setHambre(int hambre) {
		this.hambre = hambre;
	}
	public int getFelicidad() {
		return felicidad;
	}
	public void setFelicidad(int felicidad) {
		this.felicidad = felicidad;
	}

	public void alimentar() {
		if(getHambre() == 0) {
			System.out.println(getNombre() + " está satisfecho!");
			setHambre(0);
		}
		else {
			System.out.println("Alimentaste a " + nombre);
			hambre -= 50;
		}
		estadoMascota();
	}
	public void jugar() {
		setEnergia(getEnergia() - 50);
		if (getFelicidad() == 100) {
			setFelicidad(100);
		}
		else {
			setFelicidad(getFelicidad() + 50);
		}
		estadoMascota();
	}
	public void dormir() {
		System.out.println("Pusiste en la cama a " + getNombre());
		setFelicidad(getFelicidad() - 10);
		if (getFelicidad() < 10) {
			setFelicidad(0);
		}
		setEnergia(getEnergia() + 75);
		if(getEnergia() > 100)
			setEnergia(100);
		estadoMascota();
	}
	public void estadoMascota() {
		System.out.println("Felicidad: " + getFelicidad() + "\nEnergía: " + getEnergia() + "\nHambre: " + getHambre());
	}
}