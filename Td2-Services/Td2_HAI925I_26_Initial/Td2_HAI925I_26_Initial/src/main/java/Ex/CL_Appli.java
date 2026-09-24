package Ex;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Component;

import Ex.domain.CampusRepository;

import Ex.modele.Batiment;
import Ex.modele.Campus;
import Ex.service.CampusService;
import Ex.service.ICampusService;
import jakarta.transaction.Transactional;


@SpringBootApplication
public class CL_Appli implements CommandLineRunner {

		 @Autowired
		 private ICampusService cs;		 
		public static void main(String[] args) {
			SpringApplication.run(CL_Appli.class, args);
		}
		
	public void run(String... args) throws Exception {
		// test de Java Optional
		if (cs.campusParId("Triolet").isPresent())
			{System.out.println(cs.campusParId("Triolet"));}
	
	Campus	cpus = new Campus("STAPS1","Montpellier");
	Batiment bat = new Batiment();
		bat.setAnneeC(1978);
		bat.setCodeB("st_Bat_1");
		bat.setCampus(cpus);
		cs.createCampus(cpus); 
		
	   }
	
}
