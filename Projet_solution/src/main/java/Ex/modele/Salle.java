package Ex.modele;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Salle {
	@Id
	@Column(name = "numS")
	@NotBlank(message = "Le numéro de salle est obligatoire.")
	@Size(max = 16, message = "Le numéro de salle doit faire au plus 16 caractères.")
	private String numSalle;

	@Min(value = 1, message = "La capacité doit être d'au moins 1 place.")
	@Max(value = 2000, message = "La capacité ne peut pas dépasser 2000 places.")
	private int capacite;

	@NotNull(message = "Le type de salle est obligatoire.")
	@Enumerated(EnumType.STRING)
	private TypeSalle typeS;

	@Column(name = "acces")
	@NotBlank(message = "L'accessibilité est obligatoire.")
	@Pattern(regexp = "oui|non", message = "L'accessibilité doit être « oui » ou « non ».")
	private String accessibilite;

	@NotBlank(message = "L'étage est obligatoire.")
	@Size(max = 3, message = "L'étage doit faire au plus 3 caractères (ex : rdc, 1, 2).")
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
