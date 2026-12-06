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
		System.out.println("Alimentaste a " + nombre);
		hambre -= 50;
	}
	public void jugar() {
		System.out.println("Jugaste con " + nombre);
		felicidad += 50;
		energia -= 50;
	}
	public void dormir() {
		System.out.println(" va a dormir la siesta");
		setEnergia(100);
	}
}