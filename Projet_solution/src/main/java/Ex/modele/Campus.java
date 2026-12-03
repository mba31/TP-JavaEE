package Ex.modele;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Campus {

	@Id
	@NotBlank(message = "Le nom du campus est obligatoire.")
	@Size(max = 16, message = "Le nom du campus doit faire au plus 16 caractères.")
	private String nomC;

	@NotBlank(message = "La ville est obligatoire.")
	@Size(max = 20, message = "La ville doit faire au plus 20 caractères.")
	private String ville;
	
	@OneToMany(fetch = FetchType.LAZY, mappedBy="campus", cascade = CascadeType.REMOVE)
	private List<Batiment> batiments = new ArrayList<Batiment>();
	

	public Campus() {
	}
	
	
	
	public Campus(String nomC, String ville) {
		super();
		this.nomC = nomC;
		this.ville = ville;
		this.batiments = new ArrayList<Batiment>();
	}
	
	public String getNomC() {
		return nomC;
	}
	public void setNomC(String nomC) {
		this.nomC = nomC;
	}
	public String getVille() {
		return ville;
	}
	public void setVille(String ville) {
		this.ville = ville;
	}

	public List<Batiment> getBatiments() {
		return batiments;
	}

	public void setBatiments(List<Batiment> batiments) {
		this.batiments = batiments;
	}

	@Override
	public String toString() {
		return "Campus [nomC=" + nomC + ", ville=" + ville + "]";
	}
	
}
