package petLife;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		Usuario[] usuarios = new Usuario[5];
		for (int i = 0; i < usuarios.length; i++) {
            usuarios[i] = new Usuario();
        }
		Mascota[] mascotas = new Mascota[5];
		boolean ejecutarMenu = false;
		while(!ejecutarMenu) {
			System.out.println("================================================================================\r\n"
					+ "      	           ____       __  __     _ ____     \r\n"
					+ "                  / __ \\___  / /_/ /    (_) __/__   \r\n"
					+ "                 / /_/ / _ \\/ __/ /    / / /_/ _ \\  \r\n"
					+ "                / ____/  __/ /_/ /____/ / __/  __/  \r\n"
					+ "               /_/    \\___/\\__/_____/_/_/   \\___/   \r\n"
					+ "                                       \r\n"
					+ "                  ~ ¡Tu mejor amigo virtual! ~\r\n"
					+ "================================================================================\r\n"
					+ "\r\n"
					+ "  ¡Bienvenido a PetLife! Antes de comenzar, identifícate:\r\n");
			System.out.println("Nombre de Usuario: ");
			String nombreUsuario = in.nextLine();
			usuarios[0].setNombre(nombreUsuario);
			System.out.println("¡Bienvenid@: " + nombreUsuario + "!");
			System.out.println("--------------------------------------------------------------------------------");
			System.out.println("   >> Ingresa el número de tu elección: \n");
			System.out.println("(1) PERRO                (2) GATO\r\n"
					+ "      /^ ^\\                    /\\_/\\\r\n"
					+ "     / 0 0 \\                  ( o.o )\r\n"
					+ "     V\\ Y /V                   > ^ <\r\n"
					+ "      / - \\                   /     \\\r\n"
					+ "     |    \\                  (       )\r\n"
					+ "     || (__V                  \"\"\"\"\"--\r\n"
					+ "\r\n"
					+ "   (3) TORTUGA              (4) GUACAMAYA\r\n"
					+ "      _____                    \\\\\r\n"
					+ "    .'     '.                  (o>\r\n"
					+ "   /  o   o  \\                \\//\\\r\n"
					+ "  |___________|                V_/_\r\n"
					+ "    |_|   |_|                   ||\r\n"
					+ "\r\n"
					+ "--------------------------------------------------------------------------------\r\n"
					+ "   (0) para SALIR\r\n"
					+ "--------------------------------------------------------------------------------\r\n");
			int opcion;
			if (in.hasNextInt()) {
                opcion = in.nextInt();
                if (opcion > 4) {
                	System.out.println("ingrese una opción válida");
                }
            } 
			else {
                System.out.println("Ingrese un número válido.");
                in.next();
                continue;
            }
			switch(opcion) {
			case 0:
				{
					ejecutarMenu = true;
					System.out.println("¡Hasta luego!");
				}
				break;
			case 1:
				{
					Perrinho(in);
				}
				break;
			case 2:
				{
					System.out.println("niggeeeer");
				}
				break;
			case 3:
				{
					Perrinho(in);
				}
				break;
			case 4:
				{
					System.out.println("niggeeeer");
				}
				break;
			default:
				break;
			}
		}
	}
	// separé el main en varias subclases para cada mascota
	
	public static void Perrinho(Scanner entrada) {
		Perro perro = new Perro();
		Scanner in = new Scanner(System.in);
		System.out.println("   ^");
        System.out.println("  / \\__");
        System.out.println(" (     0\\__");
        System.out.println(" /         /");
        System.out.println("/   (_____/");
        System.out.println("/_____/   U");
		System.out.println("¿Cómo se va a llamar tu perro?");
		perro.setNombre(in.nextLine());
		
		System.out.println(perro.getNombre() + " quiere jugar a la pelota!");
		System.out.println("(1) Ignorar\n(2) Jugar");
		int opcion = 0;
		while(!(0 < opcion || opcion > 2))
		{
			if (in.hasNextInt()) {
				opcion = in.nextInt();
			switch(opcion) {
			case 1:
				{
					System.out.println(perro.getNombre() + " está triste.");
					System.out.println("Felicidad: " + perro.getFelicidad());
				}
				break;
			case 2:
				{
					perro.jugar();
				}
				break;
			default:
				System.out.println("Dato inválido");
				continue;
			}
		}
		opcion = 0;
		//Escoger siguiente acción!!!
		while(!(opcion == 4)) {
			System.out.println("(1) Dormir\n(2) Jugar\n(3) Alimentar\n(4) Abandonar\n(5) Ver estadísticas \n(6) Volver al menú principal");
			if(in.hasNextInt()) 
                opcion = in.nextInt();
			switch(opcion) {
			case 1:
			{
				perro.dormir();
			}
			break;
			case 2:
			{
				perro.jugar();
			}
			continue;
			case 3:
			{
				perro.alimentar();
			}
			continue;
			case 4:
			{
				System.out.println("Adiós amigo...");
				break;
			}
			case 5:
			{
				perro.estadoMascota();
			}
			case 6:
			{
				opcion = 4;
				break;
			}
			}
		}
	}
}
}