package Actividad7Yelma;

public class Main {
	String resumen;
	
	public static void main(String[] args) {
		
	     Manga manga1 = new Manga(
	           "El Principito", "Antoine de Saint-Exupéry", 30, 23, 22, "Jorge Lopez");
	     
	   
	     
	        manga1.Devolucion();
	        manga1.Prestamo();
	        
	        System.out.println("Prestados manga1: " + manga1.getPrestados());
	        manga1.Devolucion();
	        
	        System.out.println();
	     Manga manga2 = new Manga(
	    		  "Martin Fierro", "Jose Hernandez", 70, 20, 27, "Luis Lopez");
	   
	        manga2.Devolucion();
	        manga2.Prestamo();
	        
	        
	     AudioLibro audiolibro1 = new AudioLibro(
	    		 "Cien años de soledad", "Gabriel Garcia Marquez", 30, 70, 10, "Juan Valdez"
	    		 );
	     
	     AudioLibro audiolibro2 = new AudioLibro(
	    		 "Harry Potter", "JK ROWLING", 60, 30, 80, "Noelia Martinez"
	    		 );
	     
	     System.out.println("=== Manga 1 ===");
	     System.out.println(manga1);

	     System.out.println();

	     System.out.println("=== Manga 2 ===");
	     System.out.println(manga2);

	     System.out.println();

	     System.out.println("=== Audio libro 1 ===");
	     System.out.println(audiolibro1);

	     System.out.println();

	     System.out.println("=== Audio libro 2 ===");
	     System.out.println(audiolibro2);
	     }
}
