package Actividad7Yelma;

import Actividad7Yelma.Libro;

public class AudioLibro extends Libro {
	    private int duracion;
	    private String narrador;
		
	
	    public AudioLibro(String titulo, String autor, int ejemplares, int prestados,
                int duracion, String narrador) {

  super(titulo, autor, ejemplares, prestados);

  this.duracion = duracion;
  this.narrador = narrador;
}
	    public AudioLibro(AudioLibro a) {
	        this.duracion = a.duracion;
	        this.narrador = a.narrador;
	    }
		public AudioLibro () {
			super();
		}

		public int getDuracion() {
			return duracion;
		}

		public void setDuracion(int duracion) {
			this.duracion = duracion;
		}

		public String getNarrador() {
			return narrador;
		}

		public void setNarrador(String narrador) {
			this.narrador = narrador;
		}

		@Override
		public String toString() {
			return super.toString()+ " \nduracion =" + duracion + " \nnarrador=" + narrador + "";
		}
	    

		}
		

