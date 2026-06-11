package Actividad7Yelma;

import Actividad7Yelma.Libro;

public class Manga extends Libro{ //,materialDigital = Se esta aplicando la regla de herencia multiple pero el servidor de java no permite esta regla
	    private int numeroTomo;
	    private String ilustrador;
	    
		
		public Manga() {
		}

		public Manga(String titulo, String autor, int ejemplares, int prestados,
	             int numeroTomo, String ilustrador) {

	    super(titulo, autor, ejemplares, prestados);

	    this.numeroTomo = numeroTomo;
	    this.ilustrador = ilustrador;
	}
	    public Manga(Manga m) {
	        this.numeroTomo = m.numeroTomo;
	        this.ilustrador = m.ilustrador;
	    }
		public int getNumeroTomo() {
			return numeroTomo;
		}

		public void setNumeroTomo(int numeroTomo) {
			this.numeroTomo = numeroTomo;
		}

		public String getIlustrador() {
			return ilustrador;
		}

		public void setIlustrador(String ilustrador) {
			this.ilustrador = ilustrador;
		}
	    


		@Override
		public String toString() {
			return super.toString()+ "\nmanga numeroTomo=" + numeroTomo + "\nilustrador=" + ilustrador + "";
		}



	}

