package Ex.modele;

import jakarta.persistence.*;

@Entity
public class Salle {
	@Id
	@Column(name = "numS")
	private String numSalle;
	
	private int capacite;
	
	@Enumerated(EnumType.STRING)
	private TypeSalle typeS;
	
	@Column(name = "acces")
	private String accessibilite;
	
	private String etage;
	
	@ManyToOne
	@JoinColumn(name = "batiment")
	private Batiment batiment; 
	
	public Salle() {}
	
	public Salle(String numSalle, int capacite, TypeSalle typeS, String accessibilite, String etage) {
		this.numSalle = numSalle;
		this.capacite = capacite;
		this.typeS = typeS;
		this.accessibilite = accessibilite; 
		this.etage = etage;
	}
	
	public String getNumSalle() {
		return numSalle;
	}
	public void setNumSalle(String numSalle) {
		this.numSalle = numSalle;
	}
	public int getCapacite() {
		return capacite;
	}
	public void setCapacite(int capacite) {
		this.capacite = capacite;
	}
	public TypeSalle getTypeS() {
		return typeS;
	}
	public void setTypeS(TypeSalle typeS) {
		this.typeS = typeS;
	}
	public String getAccessibilite() {
		return accessibilite;
	}
	public void setAccessibilite(String accessibilite) {
		this.accessibilite = accessibilite;
	}
	public String getEtage() {
		return etage;
	}
	public void setEtage(String etage) {
		this.etage = etage;
	}

	public Batiment getBatiment() {
		return batiment;
	}

	public void setBatiment(Batiment batiment) {
		this.batiment = batiment;
	}

	@Override
	public String toString() {
		return "Salle [numSalle=" + numSalle + ", capacite=" + capacite + ", typeS=" + typeS + ", accessibilite="
				+ accessibilite + ", etage=" + etage + "]";
	}


}
