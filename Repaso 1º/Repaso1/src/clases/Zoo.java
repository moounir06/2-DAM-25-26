package clases;

public class Zoo {
	//Array de animales
	private Animal[] animales;
	
	//Contructor
	public Zoo (int maxAnimales) {
		this.animales= new Animal[maxAnimales];
	}
	
	//alta Animal
	public void altaAnimal(String nombreAnimal, double peso, String especie, String Zoo) {
		for (int i = 0; i < animales.length; i++) {
			if (animales[i]==null) {
				animales[i]=new Animal(nombreAnimal);
				animales[i].setPeso(peso);
				animales[i].setEspecie(especie);
				animales[i].setZoo(Zoo);
			}
		}
	}
	
	//buscar Animal
	public Animal buscarAnimal(String nombreAnimal) {
		for (int i = 0; i < animales.length; i++) {
			if (animales[i]==null) {
				if (animales[i].getNombreAnimal().equals(nombreAnimal)) {
					return animales[i];
				}
			}
		}
		return null;
		
	}
	
	//eliminar Animal
	public Animal eliminarAnimal(String nombreAnimal) {
		for (int i = 0; i < animales.length; i++) {
			if (animales[i]!=null) {
				if (animales[i].getNombreAnimal().equals(nombreAnimal)) {
					animales[i]=null;
				}
			}
		}
		return null;
		
	}
	
	//listar Animales
	public void listarAnimales() {
		for (int i = 0; i < animales.length; i++) {
			if (animales[i] !=null) {
				System.out.println(animales[i]);
			}
		}
	}
	
	// listar Animales por zoo
		public void listarAnimalesPorZoo(String zoo) {
			for (int i = 0; i < animales.length; i++) {
				if (animales[i] != null) {
					if (animales[i].getZoo().equals(zoo)) {					
						System.out.println(animales[i]);
					}
				}
			}
		}
	
	// cambiar nombre Animal
			public void cambiarNombreAnimal(String nombreAnimal,String nombreAnimal2) {
				for (int i = 0; i < animales.length; i++) {
					if (animales[i] != null) {
						if (animales[i].getNombreAnimal().equals(nombreAnimal)) {
							animales[i].setNombreAnimal(nombreAnimal2);
						}
					}
				}
			}

}
