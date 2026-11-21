package Ex;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

import Ex.modele.Batiment;
import Ex.modele.Salle;
import Ex.service.ICampusCapacity;
import Ex.service.IComposanteCapacity;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
        System.out.println("======");
    }

    @Bean //déclare un composant géré par Spring
    CommandLineRunner testCampusCapacity(ICampusCapacity service) {
        return args -> {

            System.out.println("=== Nombre de bâtiments par campus ===");

            service.nombreBatimentsParCampus().forEach(resultat -> {
                System.out.println(resultat[0] + " : " + resultat[1] + " bâtiments");
            });

            System.out.println("=== Nombre de salles par campus ===");

            service.nombreSallesParCampus().forEach(resultat -> {
                System.out.println(resultat[0] + " : " + resultat[1] + " salles");
            });
            
        
	        System.out.println("=== Question 2 : Salles de TD accessibles à Montpellier ===");
	
	        Long nombre = service.compterSallesTDPMR(); 
	
	        System.out.println("Nombre de salles TD de moins de 40 places accessibles PMR : " + nombre);
	        
	        
	        System.out.println("=== Question 3 : Amphis de Triolet >= 80 places ===");
	
	        service.amphiTriolet().forEach(s -> {
	            System.out.println(
	                "Salle : " + s.getNumSalle()
	                + " - Capacité : " + s.getCapacite()
	            );
	        });
	        
	        System.out.println("=== Question 4 : Capacités d'accueil ===");

	        System.out.println(
	            "Capacité du campus Triolet : "
	            + service.capaciteCampus("Triolet")
	            + " places"
	        );

	        System.out.println(
	            "Capacité du bâtiment triolet_b36 : "
	            + service.capaciteBatiment("triolet_b36")
	            + " places"
	        );
	        
	        System.out.println("=== Question 5 : Nombre de groupes de 30 étudiants ===");

	        System.out.println(
	            "Campus Triolet : "
	            + service.nombreGroupesCampus("Triolet")
	            + " groupes"
	        );

	        System.out.println(
	            "Bâtiment triolet_b36 : "
	            + service.nombreGroupesBatiment("triolet_b36")
	            + " groupes"
	        );
	        
	        System.out.println("=== Question 6 : Groupes dans les salles de cours et amphis ===");

	        System.out.println(
	            "Campus Triolet : "
	            + service.nombreGroupesCoursCampus("Triolet")
	            + " groupes"
	        );

	        System.out.println(
	            "Bâtiment triolet_b36 : "
	            + service.nombreGroupesCoursBatiment("triolet_b36")
	            + " groupes"
	        );
	        
	        System.out.println("=== Question 7 : Salles accessibles à Triolet ===");

	        service.sallesAccessiblesCampus("Triolet").forEach(s -> {
	            System.out.println(
	                "Salle : " + s.getNumSalle()
	                + " - Capacité : " + s.getCapacite()
	            );
	        });
        }; 
    }
    
    
    @Bean
    CommandLineRunner testerComposante(IComposanteCapacity service) {
        return args -> {
        	 // ==================================================
	         // 1. récupérer les salles de la FDS
	         // ==================================================
            System.out.println(
                "Nombre de salles FDS : " + service.compterSalles("FDS")
            );
             // ==================================================
	         // 2. places assises dans le bâtiment
	         // ==================================================
            
            System.out.println(
            	    "Capacité totale de la FDS : " + service.calculerCapacite("FDS")
            	);
             // ==================================================
	         // 3. compter les salles par leurs types
	         // ==================================================
            
            System.out.println("Nombre de salles par type pour la FDS :");

            for (Object[] resultat : service.compterSallesParType("FDS")) {
                System.out.println(
                    "Type : " + resultat[0] + " | Nombre : " + resultat[1]
                );
            }
	         // ==================================================
	         // 4. Salles accessibles PMR
	         // ==================================================
	            
            System.out.println("=== Salles PMR de la FDS ===");

            for (Salle salle : service.listerSallesPMR("FDS")) {
                System.out.println(salle);
            }
            
	         // ==================================================
	         // 5. Toutes les salles
	         // ==================================================
	
	         System.out.println("\n=== Liste des salles de la FDS ===");
	
	         for (Salle salle : service.listerSalles("FDS")) {
	             System.out.println(salle);
	         }
	
	
	         // ==================================================
	         // 6. Bâtiments exploités
	         // ==================================================
	
	         System.out.println("\n=== Bâtiments exploités par la FDS ===");
	
	         for (Batiment batiment : service.listerBatiments("FDS")) {
	             System.out.println(batiment);
	         }
            
            
        }; 
        
    }
    
    
}