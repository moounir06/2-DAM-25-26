package clases;

public class Artista extends  Personal {
	
	private static final long UID = 1L;
	private String estiloMusica;
	private float cache;
	
	public Artista(String dni, String nombre) {
		super(dni, nombre);
		this.estiloMusica= estiloMusica;
		this.cache= cache;	
	}
	
	
	public String getEstiloMusica() {
		return estiloMusica;
	}


	public void setEstiloMusica(String estiloMusica) {
		this.estiloMusica = estiloMusica;
	}


	public float getCache() {
		return cache;
	}


	public void setCache(float cache) {
		this.cache = cache;
	}

	

	@Override
	public int compareTo(Personal o) {
		
		return getDni().compareTo(o.getDni());
	}
	
}
