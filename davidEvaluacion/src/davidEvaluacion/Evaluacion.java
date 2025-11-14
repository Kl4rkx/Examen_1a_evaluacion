package davidEvaluacion;

import java.io.*;
import java.util.Scanner;

public class Evaluacion {

	public static void main(String[] args) {

		// Definicion de variables.
		Scanner sc = new Scanner(System.in);
		String cabecera = "";
		int contador = 0;
		int opcion = 0;
		String[] titulo = new String[0];
		String[] autor = new String[0];
		String[] genero = new String[0];
		double[] paginas = new double[0];
		double[] puntuacion = new double[0];
		File file = new File("./src/davidEvaluacion/Libros.txt");

		try {
			// Creamos un scanner del archivo
			Scanner scFile = new Scanner(file);
			// Saltamos la cabecera y la guardamos
			cabecera = scFile.nextLine();
			// Se hace un bucle para contar cuantas lineas hay
			while (scFile.hasNextLine()) {
				scFile.nextLine();
				contador++;
			}
			scFile.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

		// Asignamos el tamaño de los Arrays
		titulo = new String[contador];
		autor = new String[contador];
		genero = new String[contador];
		paginas = new double[contador];
		puntuacion = new double[contador];

		// Se cargan y muestran los datos
		cargarDatos(titulo, autor, genero, paginas, puntuacion, file);

		// Se crea el do while para la iteración del menú
		do {
			// Se muestra el menu de opciones
			System.out.println("\n===== MENÚ PRINCIPAL =====");
			System.out.println("1. Visualización de libros por género");
			System.out.println("2. Media de páginas de los libros");
			System.out.println("3. Libros con puntuación superior a la media");
			System.out.println("4. Modificar datos de un libro");
			System.out.println("5. Guardar datos en fichero");
			System.out.println("6. Diferencia entre el libro con mayor y menor puntuación");
			System.out.println("7. Salir");
			System.out.print("\nSeleccione una opción: ");
			// Se recoge el valor de opcion
			opcion = Integer.parseInt(sc.nextLine());
			// Se crea un switch case para el menú
			switch (opcion) {
			case 1:
				verLibrosGenero(titulo, autor, genero, sc);
				break;
			case 2:
				mediaPaginas(paginas);
				break;
			case 3:
				mediaPuntuacion(puntuacion, titulo);
				break;
			case 4:
				modificarDatos(titulo, autor, genero, paginas, puntuacion, sc);
				break;
			case 5:
				guardarDatos(titulo, autor, genero, paginas, puntuacion, file, cabecera, contador);
				break;
			case 6:
				diferenciaMayorMenor(titulo, puntuacion);
				break;
			default:
				if (opcion != 7) {
					System.out.println("Error: La opción de menú introducida no existe.");
				}
				break;
			}
			// Cuando el usuario introduce el 7, termina la iteración.
		} while (opcion != 7);
		// Mensaje de ejecución finalizada
		System.out.println("Ejecución finalizada.");
	}

	public static void cargarDatos(String[] titulo, String[] autor, String[] genero, double[] paginas,
			double[] puntuacion, File file) {
		String[] linea;
		try {
			// Definicion de variables.
			int i = 0;
			// Creamos un scanner del archivo
			Scanner scFile = new Scanner(file);
			// Saltamos la cabecera
			scFile.nextLine();
			// Se hace un bucle para asignar los valores de los Arrays
			while (scFile.hasNextLine()) {
				linea = scFile.nextLine().split(";");
				titulo[i] = linea[0];
				autor[i] = linea[1];
				genero[i] = linea[2];
				paginas[i] = Double.parseDouble((linea[3]));
				puntuacion[i] = Double.parseDouble((linea[4]));
				i++;
			}
			scFile.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

		// Se imprimen los datos
		System.out.println("===== LISTA DE LIBROS =====");
		System.out.println("Título | Autor | Género | Páginas | Puntuación");
		System.out.println("-----------------------------------------------");
		for (int i = 0; i < titulo.length; i++) {
			System.out.println(titulo[i] + " | " + autor[i] + " | " + genero[i] + " | "
					+ String.format("%.0f", paginas[i]) + " | " + puntuacion[i]);
		}
	}

	public static void verLibrosGenero(String[] titulo, String[] autor, String[] genero, Scanner sc) {
		// Definicion de variables
		String inputUsuario = "";
		Boolean existe = false;
		// Se pide y recoge el género
		System.out.print("\nIngrese el género: ");
		inputUsuario = sc.nextLine();
		// Se hace un bucle for para validar si el género introducido existe.
		for (int i = 0; i < titulo.length; i++) {
			if (genero[i].equalsIgnoreCase(inputUsuario)) {
				existe = true;
			}
		}
		// Si existe se imprime el resultado
		if (existe) {
			System.out.println("Título | Autor");
			System.out.println("-----------------------");
			for (int i = 0; i < titulo.length; i++) {
				if (genero[i].equalsIgnoreCase(inputUsuario)) {
					System.out.println(titulo[i] + " | " + autor[i]);
				}
			}
		}
		// Si no existe muestra error
		if (!existe) {
			System.out.println("Error: El género introducido no existe.");
		}
	}

	public static double calcularMedia(double[] parametro) {
		// Definicion de variables
		double suma = 0.0;
		double media = 0.0;
		// Se hace un bucle para conseguir la suma total
		for (double numeros : parametro) {
			suma += numeros;
		}
		// Se hace la media
		media = suma / parametro.length;
		// Se retorna el valor media
		return media;
	}

	public static void mediaPaginas(double[] paginas) {
		// Definicion de variables.
		double media = calcularMedia(paginas);

		// Se imprime el resultado
		// String format es para mostrar 2 decimales.
		System.out.println(
				"El promedio de páginas para los " + paginas.length + " libros es " + String.format("%.2f", media));
	}

	public static void mediaPuntuacion(double[] puntuacion, String[] titulo) {
		// Definicion de variables.
		double media = calcularMedia(puntuacion);

		// Se imprime el resultado
		// String format es para mostrar 2 decimales.
		System.out.println(
				"La media de puntuación para los " + puntuacion.length + " libros es " + String.format("%.2f", media));

		// Se hace un bucle for para imprimir los titulos
		System.out.println("Los libros con puntuación superior a la media son: ");
		for (int i = 0; i < puntuacion.length; i++) {
			if (puntuacion[i] > media) {
				System.out.println(titulo[i]);
			}
		}
	}

	public static void modificarDatos(String[] titulo, String[] autor, String[] genero, double[] paginas,
			double[] puntuacion, Scanner sc) {
		// Definición de variables
		String inputUsuario = "";
		double inputOpcion = -1;
		Boolean existe = false;
		int indice = 0;

		// Se pide y recoge el titulo
		System.out.print("Ingrese el título del libro a modificar: ");
		inputUsuario = sc.nextLine();

		// Se comprueba si existe
		for (int i = 0; i < titulo.length; i++) {
			if (titulo[i].equalsIgnoreCase(inputUsuario)) {
				existe = true;
				indice = i;
			}
		}

		// Si existe se hacen las modificaciones
		if (existe) {
			// Se pide el nuevo autor
			System.out.print("Nuevo autor: ");
			inputUsuario = sc.nextLine();
			// Se modifica el valor
			autor[indice] = inputUsuario;

			// Se pide el nuevo género
			System.out.print("Nuevo género: ");
			inputUsuario = sc.nextLine();
			// Se modifica el valor
			genero[indice] = inputUsuario;

			// Se pide el valor de paginas
			while (inputOpcion < 0.0 || inputOpcion > 1000) {
				System.out.print("Número de páginas: ");
				inputOpcion = Double.parseDouble(sc.nextLine());
				if (inputOpcion < 0.0 || inputOpcion > 1000) {
					System.out.println("Error: El valor introducido no es válido.");
				}
			}
			// Se modifica el valor
			paginas[indice] = inputOpcion;

			// Se reinicia el valor de inputOpcion
			inputOpcion = -1;

			// Se pide el valor de puntuación
			while (inputOpcion < 0 || inputOpcion > 1000) {
				System.out.print("Puntuación: ");
				inputOpcion = Double.parseDouble(sc.nextLine());
				if (inputOpcion < 0 || inputOpcion > 1000) {
					System.out.println("Error: El valor introducido no es válido.");
				}
			}
			// Se modifica el valor
			puntuacion[indice] = inputOpcion;

			// Se imprime el log
			System.out.println("Datos modificados correctamente.");
		}

		if (!existe) {
			System.out.println("Error: El libro introducido no existe.");
		}

	}

	public static void guardarDatos(String[] titulo, String[] autor, String[] genero, double[] paginas,
			double[] puntuacion, File file, String cabecera, int contador) {
		// Definición de variables
		String linea = "";
		// Try catch
		try {
			PrintWriter pw = new PrintWriter(file);
			BufferedWriter bw = new BufferedWriter(pw);

			bw.write(cabecera + "\n");
			bw.flush();

			for (int i = 0; i < contador; i++) {
				linea = titulo[i] + ";" + autor[i] + ";" + genero[i] + ";" + String.format("%.0f", paginas[i]) + ";"
						+ String.format("%.0f", puntuacion[i]) + "\n";
				bw.write(linea);
				bw.flush();
			}
			bw.close();
			// Log
			System.out.println("Datos guardados correctamente en el archivo.");
		} catch (Exception e) {
			System.out.println("Error: Los datos no se han guardado en el fichero.");
		}

	}

	public static void diferenciaMayorMenor(String[] titulo, double[] puntuacion) {
		// Definicion de variables
		double max = Double.MAX_VALUE;
		double min = Double.MIN_VALUE;
		int indiceMenor = -1;
		int indiceMayor = -1;
		double diferencia = 0;

		// Bucle for para conseguir los indices
		for (int i = 0; i < titulo.length; i++) {
			if (max > puntuacion[i]) {
				max = puntuacion[i];
				indiceMenor = i;
			}

			if (min < puntuacion[i]) {
				min = puntuacion[i];
				indiceMayor = i;
			}
		}
		// Sacamos la diferencia
		diferencia = puntuacion[indiceMayor] - puntuacion[indiceMenor];

		// Se imprime el resultado
		System.out.println("Libro con mayor puntuación: " + titulo[indiceMayor] + " ("
				+ String.format("%.2f", puntuacion[indiceMayor]) + ")");
		System.out.println("Libro con menor puntuación: " + titulo[indiceMenor] + " ("
				+ String.format("%.2f", puntuacion[indiceMenor]) + ")");
		System.out.println("La diferencia entre ellos es: " + String.format("%.2f", diferencia));

	}

}
