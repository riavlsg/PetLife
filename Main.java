package petLife;
import java.util.Scanner;

public class Main {
	static boolean ejecutarMenu = false;
	static String especie = "";
	
	public static void main(String[] args) 
	{
		Scanner in = new Scanner(System.in);
		Usuario[] usuarios = new Usuario[5];
		int totalUsuarios = 0;
		int opcion = 0;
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
					+ "¡Bienvenido a PetLife! Antes de comenzar, identifícate:\n");
			System.out.println("========== MENÚ PRINCIPAL ==========");
            System.out.println("[1] Registrar usuario");
            System.out.println("[2] Ver usuarios / cambiar de usuario");
            System.out.println("[0] Salir de PetLife");
            if (in.hasNextInt()) {
                opcion = in.nextInt();
            }
            switch (opcion) {
            case 1:
                if (totalUsuarios == 5) {
                    System.out.println("Ya se alcanzó el máximo de usuarios.");
                    break;
                }
                System.out.print("Nombre del nuevo usuario: ");
                in.nextLine();
                String nombre = in.nextLine();
                if (nombre.isEmpty()) {
                    System.out.println("El nombre no puede estar vacío.");
                    break;
                }
                usuarios[totalUsuarios] = new Usuario(nombre);
                totalUsuarios++;
                System.out.println("Usuario registrado correctamente.");
                Mascotas(in, usuarios[totalUsuarios - 1]);
                break;

            case 2:
                if (totalUsuarios == 0) {
                    System.out.println("Todavía no hay usuarios registrados.");
                } 
                else 
                {
                	for(int i = 0; i < totalUsuarios; i++)
                	{
                		System.out.println("[" + (i + 1) + "]. " + usuarios[i].nombre);
                	}
                	System.out.println("¿Qué usuario quieres ser?");
                	int eleccion = 0;
                	if (in.hasNextInt()) {
                        eleccion = in.nextInt();
                    }
                	if(eleccion > 0 && eleccion <= totalUsuarios)
                	{                              	          
                		if(usuarios[eleccion - 1].tieneMascota())
                		{
                			Mascota mascotita = usuarios[eleccion - 1].getMascota();
                			if (mascotita instanceof Perro) {
                                System.out.println("¡Bienvenido de vuelta! Tu perro " 
                			+ mascotita.getNombre() + " te extrañaba.");
                                Animal(in, usuarios[eleccion - 1], null);
                            } 
                            else if (mascotita instanceof Gato) {
                                System.out.println("¡Bienvenido de vuelta! Tu gato " 
                            + mascotita.getNombre() + " te extrañaba.");      
                                Animal(in, usuarios[eleccion - 1], null);
                            } 
                            else if (mascotita instanceof Tortuga) {
                                System.out.println("¡Bienvenido de vuelta! Tu tortuga " 
                            + mascotita.getNombre() + " te extrañaba.");
                                Animal(in, usuarios[eleccion - 1], null);
                            } 
                            else if (mascotita instanceof Guacamaya) {
                                System.out.println("¡Bienvenido de vuelta! Tu guacamaya " 
                            + mascotita.getNombre() + " te extrañaba.");
                                Animal(in, usuarios[eleccion - 1], null);
                            }
                		}
                		else
                			Mascotas(in, usuarios[eleccion - 1]);
                	}
                	else
                		break;	
                }
                break;                
            case 0:
                ejecutarMenu = true;
                System.out.println("¡Gracias por jugar PetLife!");
                break;

            default:
                System.out.println("Opción no válida.");
        }
    }
}
	public static void Mascotas(Scanner in, Usuario usuarioActual)
	{
		boolean salir = false;
		while(!(salir))
		{
			Mascota[] mascotas = new Mascota[5];
			System.out.println("--------------------------------------------------------------------------------");
			System.out.println("   >> Ingresa el número de tu elección: \n");
			System.out.println(""
					+ "   [1] PERRO                [2] GATO\r\n"
					+ "      /^ ^\\                    /\\_/\\\r\n"
					+ "     / 0 0 \\                  ( o.o )\r\n"
					+ "     V\\ Y /V                   > ^ <\r\n"
					+ "      / - \\                   /     \\\r\n"
					+ "     |    \\                  (       )\r\n"
					+ "     || (__V                  \"\"\"\"\"--\r\n"
					+ "\r\n"
					+ "   [3] TORTUGA              [4] GUACAMAYA\r\n"
					+ "      _____                    \\\\\r\n"
					+ "    .'     '.                  (o>\r\n"
					+ "   /  o   o  \\                \\//\\\r\n"
					+ "  |___________|                V_/_\r\n"
					+ "    |_|   |_|                   ||\r\n"
					+ "\r\n"
					+ "--------------------------------------------------------------------------------\r\n"
					+ "   [0] para SALIR al menú principal\r\n"
					+ "--------------------------------------------------------------------------------\r\n");
				int opcion;
				if (in.hasNextInt()) {
	                opcion = in.nextInt();
	                if (opcion > 4 || opcion < 0) {
	                	System.out.println("ingrese una opción válida");
	                	continue;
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
						salir = true;
						System.out.println("¡Hasta luego!");
					}
					break;
				case 1:
					{
						Perro perro = new Perro();	
						Mascota mascotaEspecie = perro;
						especie = "perro";
						salir = Animal(in, usuarioActual, mascotaEspecie);
					}
					break;
				case 2:
					{
						Gato gato = new Gato();
						Mascota mascotaEspecie = gato;
						especie = "gato";
						salir = Animal(in, usuarioActual, mascotaEspecie);
					}
					break;
				case 3:
					{
						Tortuga tortuga = new Tortuga();
						Mascota mascotaEspecie = tortuga;
						especie = "tortuga";
						salir = Animal(in, usuarioActual, mascotaEspecie);
					}
					break;
				case 4:
					{
						Guacamaya guacamaya = new Guacamaya();
						Mascota mascotaEspecie = guacamaya;
						especie = "guacamaya";
						salir = Animal(in, usuarioActual, mascotaEspecie);
					}
					break;
				default:
					break;
				}
			}
		}
	public static boolean Animal(Scanner entrada, Usuario usuarioActual, Mascota mascotaEspecie) {	
		Scanner in = new Scanner(System.in);
		   
        if(usuarioActual.tieneMascota() == false)
        {        	
			System.out.print("¿Cómo se va a llamar tu " + especie + "? ");
			mascotaEspecie.setNombre(in.nextLine());
        }
        //No encontré forma de optimizarlo ACT: Sí encontré jeje
        if(!(usuarioActual.tieneMascota()))    
        	usuarioActual.setMascota(mascotaEspecie);
        //Eventos basados en probabilidades al inicializar la mascota por primera vez
        if(usuarioActual.getMascota().getHambre() >= 60)
        {
        	eventoHambre(in, usuarioActual, mascotaEspecie);
        }
        if(usuarioActual.getMascota().getFelicidad() < 65 && usuarioActual.getMascota().getEnergia() >= 20)
        {
        	eventoJugar(in, usuarioActual, mascotaEspecie);   
        }
        //Evento que sucede el 100% de veces al inicializar la mascota cualquier vez
        eventoNecesidad(in, usuarioActual, mascotaEspecie);   
		int opcion = 0;
		//Escoger siguiente acción!!!
		while(!(opcion == 5)) {
			System.out.println("(1) Dormir\n(2) Jugar\n(3) Alimentar\n(4) Pasar día \n(5) Menú principal ");
			if(in.hasNextInt()) 
                opcion = in.nextInt();
			switch(opcion) {
			case 1:
			{
				usuarioActual.getMascota().dormir();
			}
			break;
			case 2:
			{
				usuarioActual.getMascota().jugar();
			}
			continue;
			case 3:
			{
				usuarioActual.getMascota().alimentar();
			}
			continue;
			case 4:
			{
				if(usuarioActual.getMascota().getHambre() < 60)
				{
					System.out.println("Buenas noches " + usuarioActual.getMascota().getNombre() + "🌑🌑🌑😴😴" );
					try {
						Thread.sleep(750);
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					System.out.println("...");
					usuarioActual.getMascota().triste();
					usuarioActual.getMascota().hambre();
					usuarioActual.getMascota().hambre();
					try {
						Thread.sleep(1000);
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					System.out.println("¡Buenos días! ☀️☀️☀️");
				    eventoNecesidad(in, usuarioActual, mascotaEspecie);
				}
				else
					System.out.println( usuarioActual.getMascota().getNombre() + " tiene demasiada hambre para pasar la noche...");
				   			    
			}
			continue;
			case 5:
			{
				System.out.println("Adiós amigo...");
				try {
					Thread.sleep(1500);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				return true;		
			}
			default:
				opcion = 0;
				break;
			}
		}
	return false;
}
	public static void eventoJugar(Scanner entrada, Usuario usuarioActual, Mascota mascotaEspecie)
	{
		Scanner in = new Scanner(System.in);
		int opcion = 0;
		while(!(0 < opcion || opcion > 2))
		{
			System.out.println("¡" + usuarioActual.getMascota().getNombre() + " quiere jugar contigo!");
    		System.out.println("(1) Ignorar\n(2) Jugar");
			if (in.hasNextInt()) {
				opcion = in.nextInt();
			switch(opcion) {
			case 1:
				{
					usuarioActual.getMascota().triste();
					System.out.println(usuarioActual.getMascota().getNombre() + " está triste.");					
					usuarioActual.getMascota().estadoMascota();
				}
				break;
			case 2:
				{
					usuarioActual.getMascota().jugar();
				}
				break;
			default:
				System.out.println("Dato inválido");
				continue;
			}
		}
	}
}
	public static void eventoHambre(Scanner entrada, Usuario usuarioActual, Mascota mascotaEspecie) {
		Scanner in = new Scanner(System.in);
		int opcion = 0;
		while(!(0 < opcion || opcion > 2))
		{
			System.out.println(obtenerMensajeHambre(usuarioActual, mascotaEspecie));
			System.out.println("(1) Ignorar\n(2) Alimentar");
			if (in.hasNextInt()) {
				opcion = in.nextInt();
			switch(opcion) {
			case 1:
				{
					usuarioActual.getMascota().triste();
					usuarioActual.getMascota().hambre();
					System.out.println(usuarioActual.getMascota().getNombre() + " está triste y hambriento...");					
					usuarioActual.getMascota().estadoMascota();
				}
				break;
			case 2:
				{
					usuarioActual.getMascota().alimentar();
				}
				break;
			default:
				System.out.println("Dato inválido");
				continue;
				}
			}
		}
	}
	
	public static void eventoNecesidad(Scanner entrada, Usuario usuarioActual, Mascota mascotaEspecie) {
		int opcion = 0;
	    if (usuarioActual.getMascota() instanceof Gato) {
	        System.out.println(usuarioActual.getMascota().getNombre() + " quiere intentar cazar..."); 
	    } else if (usuarioActual.getMascota() instanceof Perro) {
	        System.out.println(usuarioActual.getMascota().getNombre() + " quiere salir a correr..."); 
	    } else if (usuarioActual.getMascota() instanceof Tortuga) {
	        System.out.println(usuarioActual.getMascota().getNombre() + " quiere estar bajo el agua..."); 
	    } else {
	        System.out.println(usuarioActual.getMascota().getNombre() + " quiere probar sus alas..."); 
	    }	
	    while(opcion != 1 && opcion != 2)
	    {
			System.out.println("(1) Realizar actividad");
			System.out.println("(2) Ignorar...");
	    	if (entrada.hasNextInt()) {
				opcion = entrada.nextInt();
		    }
		    if(opcion == 1)
		    {
		    	System.out.println("¡" + usuarioActual.getMascota().getNombre() + " se siente mucho mejor!");
		    	usuarioActual.getMascota().necesidadUnica();
		    	usuarioActual.getMascota().estadoMascota();
		    	if(usuarioActual.getMascota().getHambre() > 65)
		    		System.out.println(usuarioActual.getMascota().getNombre() + " podría comer algo...");
		    }
		    else if(opcion == 2)
		    {
		    	System.out.println("Procura a tu " + usuarioActual.getMascota().getNombre());
		    	usuarioActual.getMascota().triste();
		    	usuarioActual.getMascota().triste();
		    	usuarioActual.getMascota().estadoMascota();
		    }	  
	    }
	}
	private static String obtenerMensajeHambre(Usuario usuarioActual, Mascota mascotaEspecie) {
	    if (usuarioActual.getMascota() instanceof Gato) {
	        return usuarioActual.getMascota().getNombre() + " quiere comer pollito...";
	    } else if (usuarioActual.getMascota() instanceof Perro) {
	        return usuarioActual.getMascota().getNombre() + " quiere comer croquetas...";
	    } else if (usuarioActual.getMascota() instanceof Tortuga) {
	        return usuarioActual.getMascota().getNombre() + " quiere comer zanahoria...";
	    } else {
	        return usuarioActual.getMascota().getNombre() + " quiere comer fruta...";
	    }
	}
}