package Ex.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import Ex.modele.Role;

@Configuration
public class SecurityConfig {

    // Noms des rôles, repris de l'énumération Role (évite les fautes de frappe)
    private static final String ADMIN        = Role.ADMIN.name();
    private static final String GESTIONNAIRE = Role.GESTIONNAIRE.name();
    private static final String ENSEIGNANT   = Role.ENSEIGNANT.name();

    // Algorithme de chiffrement des mots de passe
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Règles d'accès : lues de haut en bas, la PREMIÈRE règle qui correspond s'applique
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .authorizeHttpRequests(auth -> auth

                // 1. Ressources statiques et page d'erreur interne : accessibles sans connexion
                //    (sinon /error et /favicon.ico sont mémorisés comme « page demandée »
                //     et l'utilisateur y est renvoyé après sa connexion)
                .requestMatchers("/images/**", "/favicon.ico", "/error", "/acces-refuse").permitAll()

                // 1 bis. Administration des comptes : ADMIN uniquement
                .requestMatchers("/admin/**").hasRole(ADMIN)
                
                // 2. Suppression : ADMIN uniquement
                .requestMatchers("/*/delete/**").hasRole(ADMIN)

                // 3. Ajout, modification, association : GESTIONNAIRE et ADMIN
                .requestMatchers(
                        "/*/new", "/*/create",                    // bâtiments, salles, composantes
                        "/campus/newCampus", "/campus/processNewCampus",
                        "/*/edit/**", "/*/update/**",
                        "/*/*/associer", "/*/*/dissocier/**"
                ).hasAnyRole(GESTIONNAIRE, ADMIN)

                // 4. Requêtes et statistiques : ENSEIGNANT, GESTIONNAIRE et ADMIN
                .requestMatchers("/requetes", "/requetes/**").hasAnyRole(ENSEIGNANT, GESTIONNAIRE, ADMIN)

                // 5. Toute autre écriture (notamment l'API Spring Data REST : POST /salles,
                //    DELETE /campuses/…) : ADMIN uniquement
                .requestMatchers(HttpMethod.POST, "/**").hasRole(ADMIN)
                .requestMatchers(HttpMethod.PUT, "/**").hasRole(ADMIN)
                .requestMatchers(HttpMethod.PATCH, "/**").hasRole(ADMIN)
                .requestMatchers(HttpMethod.DELETE, "/**").hasRole(ADMIN)

                // 6. Tout le reste (consultation) : il suffit d'être connecté
                .anyRequest().authenticated()
            )

            // Connexion par formulaire, avec notre propre page (LoginController + login.html)
            .formLogin(form -> form
                .loginPage("/login")              // GET /login : notre page ; POST /login : traité par Spring
                .defaultSuccessUrl("/index")      // après connexion, vers l'accueil
                .permitAll()
            )

            // Déconnexion (retour vers /login?logout, géré par notre page de connexion)
            .logout(logout -> logout
                .permitAll()
            )

            // Action interdite pour le rôle : afficher notre page au lieu d'une erreur 403 brute
            .exceptionHandling(exception -> exception
                .accessDeniedPage("/acces-refuse")
            );

        return http.build();
    }
}