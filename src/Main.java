import java.util.Scanner;
import java.util.ArrayList;
public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String nombreusuario;
		String correousuario;
		String claveusuario;
		boolean correoduplicado=true;
		boolean clavevalida=true;
	
		int opcion=0;
		ArrayList<Usuario>listausuario=new ArrayList<>();
		do {
			System.out.println("1-registrar nuevo usuario");
			System.out.println("2-mostrar usuarios");
			System.out.println("3-salir");
			System.out.println("seleccione una opcion");
			opcion=sc.nextInt();
			sc.nextLine();
			switch(opcion) {
			
			case 1:
				do {
				System.out.println("--------------------------");
				System.out.println("1-registrar nuevo usuario");
				System.out.println("--------------------------");
				System.out.println("ingrese nombre de usuario");
				nombreusuario=sc.nextLine();
				if(nombreusuario.isBlank()) {
					System.out.println("nombre no puede estar vacio");
				}else if(nombreusuario.matches("^[a-zA-Z\\s]+$")) {
					System.out.println("nombre valido");
					
				}else {
					System.out.println("nombre invalido");
				}
				}while(nombreusuario.isBlank()||!nombreusuario.matches("^[a-zA-Z\\s]+$"));
				
				System.out.println("--------------------------");
				do {
					correoduplicado=false;
					System.out.println("ingrese correo de usuario");
					correousuario=sc.nextLine();
					if(correousuario.isBlank()) {
						System.out.println("correo no puede estar vacio");
					}else if(!correousuario.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")) {
						System.out.println("formato de correo invalido");
					}else {
						for(Usuario UsuarioExistente:listausuario) {
							if(correousuario.equalsIgnoreCase(UsuarioExistente.getCorreo())){
								correoduplicado=true;
								System.out.println("El correo ya esta registrado.por favor  ingrese otro correo");
								break;
							}
					}
					if(!correoduplicado) {
						System.out.println("correo valido");
					}
					}
				}while(correousuario.isBlank()||!correousuario.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")||correoduplicado);	
				
				
				System.out.println("--------------------------");
				do {
					clavevalida=true;
					System.out.println("ingrese clave de usuario");
					claveusuario=sc.nextLine();
					if(claveusuario.isBlank()) {
						System.out.println("clave no puede estar vacio");
						clavevalida=false;
					}else if(claveusuario.length()<8) {
							System.out.println("la clave debe tener minimo 8 digitos");
							clavevalida=false;
					
					}else {
						if(claveusuario.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9]).{8,}$")) {
							System.out.println("clave valida");
						}else {
							System.out.println("clave invalida");
							System.out.println("debe tener minimo 8 caracteres");
							System.out.println("debe tener minimo una mayuscula");
							System.out.println("debe tener minimo una minuscula");
							System.out.println("debe tener minimo un numero");
							clavevalida=false;
					}
					}		
					}while(!clavevalida);
				Usuario nuevousuario=new Usuario(nombreusuario,correousuario,claveusuario);
				listausuario.add(nuevousuario);
			case 2:
				System.out.println("--------------------------");
				System.out.println("usuarios registrados ");
				System.out.println("--------------------------");
				if(listausuario.isEmpty()) {
					System.out.println("lista de usuarios vacia");
				}else {
					for(Usuario u :listausuario) {
						System.out.println("--------------------------");
						System.out.println("nombre: "+u.getNombre());
						System.out.println("correo: "+u.getCorreo());
						System.out.println("--------------------------");
					}
				}
				}
			}while (opcion !=3);
		}
}	
	



