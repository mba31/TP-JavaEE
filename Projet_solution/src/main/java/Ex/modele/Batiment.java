package Ex.modele;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Batiment {

	@Id
	@NotBlank(message = "Le code du bâtiment est obligatoire.")
	@Size(max = 16, message = "Le code du bâtiment doit faire au plus 16 caractères.")
	private String codeB;

	@Min(value = 1800, message = "L'année de construction doit être au moins 1800.")
	@Max(value = 2100, message = "L'année de construction doit être au plus 2100.")
	private int anneeC;
	
	@ManyToOne
	@JoinColumn(name="campus")
	private Campus campus;
	
	@OneToMany(mappedBy = "batiment")
	private List<Salle> salles = new ArrayList<Salle>();
	
	@ManyToMany
	@JoinTable(
	    name = "Exploite",
	    joinColumns = @JoinColumn(name = "building"),
	    inverseJoinColumns = @JoinColumn(name = "team")
	)
	
	private List<Composante> composantes = new ArrayList<>();
	
	public Batiment() {} 
	
	public Batiment(String codeB, int anneeC, Campus campus) {
		super();
		this.codeB = codeB;
		this.anneeC = anneeC;
		this.campus = campus;
	}

	public String getCodeB() {
		return codeB;
	}

	public void setCodeB(String codeB) {
		this.codeB = codeB;
	}

	public int getAnneeC() {
		return anneeC;
	}

	public void setAnneeC(int anneeC) {
		this.anneeC = anneeC;
	}

	public Campus getCampus() {
		return campus;
	}

	public void setCampus(Campus campus) {
		this.campus = campus;
	}
	
	public List<Salle> getSalles() {
		return salles;
	}

	public void setSalles(List<Salle> salles) {
		this.salles = salles;
	}

	@Override
	public String toString() {
		return "Batiment [codeB=" + codeB  + ", anneeC=" + anneeC + "]";
	}
	
	
	public List<Composante> getComposantes() {
	    return composantes;
	}
	
	
}
