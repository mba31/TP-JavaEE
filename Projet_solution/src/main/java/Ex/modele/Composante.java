package Ex.modele;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Composante {
	@Id
	@NotBlank(message = "L'acronyme est obligatoire.")
	@Size(max = 8, message = "L'acronyme doit faire au plus 8 caractères.")
	private String acronyme;
	
	@NotBlank(message = "Le nom est obligatoire.")
	@Size(max = 50, message = "Le nom doit faire au plus 50 caractères.")
	private String nom;
	
	@NotBlank(message = "Le responsable est obligatoire.")
	@Size(max = 30, message = "Le responsable doit faire au plus 30 caractères.")
	private String responsable;
	
	public Composante() {}
	 
	 public Composante (String acronyme, String nom, String responsable) {
		 this.acronyme = acronyme;
		 this.nom = nom;
		 this.responsable = responsable;
	 }
	 
	@ManyToMany(mappedBy = "composantes")
	private List<Batiment> batiments = new ArrayList<>();
	
	public String getAcronyme() {
		return acronyme;
	}
	public void setAcronyme(String acronyme) {
		this.acronyme = acronyme;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getResponsable() {
		return responsable;
	}
	public void setResponsable(String responsable) {
		this.responsable = responsable;
	}
	
	@Override
	public String toString() {
		return "Composante [acronyme=" + acronyme + ", nom=" + nom + ", responsable=" + responsable + "]";
	}
	
	
	
	

}
