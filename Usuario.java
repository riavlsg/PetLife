package petLife;

public class Usuario {
	String nombre;
	private Mascota mascota;

	public Usuario(String nombre) {
        this.nombre = nombre;
        this.mascota = null;
    }
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public Mascota getMascota() {
		return mascota;
	}
	public void setMascota(Mascota mascota) {
		this.mascota = mascota;
	}

    public boolean tieneMascota() {
        return mascota != null;
    }
}