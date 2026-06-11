package Actividad7Yelma;

import Actividad7Yelma.Libro;



public class Libro {
    private String titulo;
    private String autor;
    private int ejemplares;
    private int prestados;

    //constructor por defecto
    public Libro() {
    }

    //constructor con parámetros
    public Libro(String titulo, String autor, int ejemplares, int prestados) {                                    
        this.titulo = titulo;
        this.autor = autor;
        this.ejemplares = ejemplares;
        this.prestados = prestados;
    }


     public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public int getEjemplares() {
		return ejemplares;
	}

	public void setEjemplares(int ejemplares) {
		this.ejemplares = ejemplares;
	}
	
	public int getPrestados() {
		return prestados;
	}

	public void setPrestados(int prestados) {
		this.prestados = prestados;
	}

	 public boolean Prestamo() {
    	 
		if (ejemplares >0 ) {
			ejemplares --;
			prestados ++;
			return true;
			} else {
				System.out.println("Sin Stock");
				return false;
			}}
		
		public boolean Devolucion() {

		    if (prestados > 0) {
		        prestados--;
		        ejemplares++;
		        return true;
		    } else {
		        System.out.println("No se prestó");
		        return false;
		    }
		
		}
		
		@Override
		public String toString() {
			return "libro titulo=" + titulo + "\nautor =" + autor + "\nejemplares=" + ejemplares + "\nprestados="
					+ prestados + "";
		}


		
}

