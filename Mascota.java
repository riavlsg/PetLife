package petLife;

import java.util.Random;

public class Mascota {
	Random rand = new Random();
    private String nombre;
    private int edad;
    private int energia = 70;
    private int hambre = rand.nextInt(85) + 25;
    private int felicidad = rand.nextInt(60) + 25;
    private boolean necesidadUnica = true;  
 

    public Mascota() {
    }

    public Mascota(String nombre, int edad, int energia, int hambre, int felicidad, boolean necesidadUnica) {
        this.nombre = nombre;
        this.edad = edad;
        this.energia = limitar(energia);
        this.hambre = limitar(hambre);
        this.felicidad = limitar(felicidad);
        this.necesidadUnica = necesidadUnica;
    }

    private int limitar(int valor) {
        return Math.max(0, Math.min(100, valor));
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    public boolean getNecesidadUnica() { return necesidadUnica; }
    public void setNecesidadUnica(boolean necesidadUnica) { this.necesidadUnica = necesidadUnica; }
    public int getEnergia() { return energia; }
    public void setEnergia(int energia) { this.energia = limitar(energia); }
    public int getHambre() { return hambre; }
    public void setHambre(int hambre) { this.hambre = limitar(hambre); }
    public int getFelicidad() { return felicidad; }
    public void setFelicidad(int felicidad) { this.felicidad = limitar(felicidad); }

    public void alimentar() {
        if (hambre == 0) {
            System.out.println(nombre + " está satisfecho, no necesitas alimentarlo por ahora.");
        } else {
            setHambre(hambre - 50);
            System.out.println("Alimentaste a " + nombre + ".");
        }
        estadoMascota();
    }

    public void jugar() {
        if (energia < 20) {
            System.out.println(nombre + " está demasiado cansado para jugar. Déjalo descansar.");
        } 
        else if (hambre >= 70)
        {
        	System.out.println(nombre + " está demasiado hambriento para jugar. Dale de comer.");
        }
        else {
            setEnergia(energia - 20);
            setHambre(hambre + 10);
            setFelicidad(felicidad + 25);
            System.out.println("¡Jugaste con " + nombre + "!");
        }
        estadoMascota();
    }

    public void dormir() {
        if (getEnergia() == 100) {
        	System.out.println(nombre + " no tiene sueño.");
        	setEnergia(getEnergia());
        }
        else {
        	System.out.println("Shh... " + nombre + " está durmiendo.");
            setEnergia(energia + 50);
            setHambre(hambre + 10);
            setFelicidad(felicidad - 5);
        }
        estadoMascota();
    }
    
    public void triste() {
    	setFelicidad(felicidad - 20);
    }
    
    public void hambre() {
    	setHambre(hambre + 30);
    }
    
    public void necesidadUnica() {
    	setNecesidadUnica(false);
    	setHambre(hambre + 30);
    	setEnergia(energia - 25);
    	setFelicidad(felicidad + 50);
    }
    
    public void estadoMascota() {
        System.out.println("\n===== ESTADÍSTICAS DE " + nombre.toUpperCase() + " =====");
        imprimirBarras(energia, hambre, felicidad);
    }

    public static String crearBarra(String etiqueta, int valor) {
        int porcentaje = Math.max(0, Math.min(100, valor));
        int totalBloques = 20;
        int bloquesLlenos = (int) Math.round((porcentaje / 100.0) * totalBloques);
        StringBuilder sb = new StringBuilder(etiqueta).append(" [");
        for (int i = 0; i < totalBloques; i++) {
            sb.append(i < bloquesLlenos ? "█" : "░");
        }
        return sb.append("] ").append(porcentaje).append("%").toString();
    }

    public static void imprimirBarras(int energia, int hambre, int felicidad) {
        System.out.println(crearBarra("Energía  ", energia));
        System.out.println(crearBarra("Hambre   ", hambre));
        System.out.println(crearBarra("Felicidad", felicidad));
        System.out.println("");
    }
}