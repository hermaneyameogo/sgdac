package dgsi.sgdac.service;

import dgsi.sgdac.model.Direction;
import dgsi.sgdac.model.Role;
import dgsi.sgdac.model.ServiceEntity;
import dgsi.sgdac.model.Utilisateur;
import dgsi.sgdac.repository.DirectionRepository;
import dgsi.sgdac.repository.ServiceRepository;
import dgsi.sgdac.repository.UtilisateurRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final DirectionRepository directionRepository;
    private final ServiceRepository serviceRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(DirectionRepository directionRepository, ServiceRepository serviceRepository,
                           UtilisateurRepository utilisateurRepository, PasswordEncoder passwordEncoder) {
        this.directionRepository = directionRepository;
        this.serviceRepository = serviceRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (utilisateurRepository.count() > 0) return;

        Direction dgDir = saveDirection("Direction Générale", "DG", true);
        Direction dfs = saveDirection("Direction de la Formation et du Support", "DFS", true);
        Direction drs = saveDirection("Direction des Réseaux et Systèmes", "DRS", true);
        Direction dle = saveDirection("Direction de l'Ingénierie Logicielle et de l'Exploitation", "DLE", true);
        Direction dpe = saveDirection("Direction des Prestations Externes", "DPE", true);
        Direction sa = saveDirection("Structures d'Appui", "SA", false);

        ServiceEntity sst = saveService("Service Support Technique", "SST", dfs);
        ServiceEntity sfu = saveService("Service Formation des Utilisateurs", "SFU", dfs);
        ServiceEntity sic = saveService("Service des Infrastructures de Communication", "SIC", drs);
        ServiceEntity sgs = saveService("Service Gestion des Systèmes", "SGS", drs);
        ServiceEntity sei = saveService("Service Équipements Informatiques", "SEI", drs);
        ServiceEntity sec = saveService("Service Collaboration Électronique", "SEC", drs);
        ServiceEntity sda = saveService("Service Développement des Applications", "SDA", dle);
        ServiceEntity sea = saveService("Service Exploitation des Applications", "SEA", dle);
        ServiceEntity sat = saveService("Service Assistance et Traitement", "SAT", dpe);
        ServiceEntity src = saveService("Service Relation Clientèle", "SRC", dpe);
        ServiceEntity srhService = saveService("Service des Ressources Humaines", "SRH", sa);
        ServiceEntity sfm = saveService("Service Financier et du Matériel", "SFM", sa);
        ServiceEntity scrp = saveService("Service de la Communication et des Relations Publiques", "SCRP", sa);
        ServiceEntity sad = saveService("Service des Archives et de la Documentation", "SAD", sa);
        ServiceEntity cciSe = saveService("Cellule du Contrôle Interne et de Suivi-Évaluation", "CCI-SE", sa);

        saveUser("Admin", "Système", "M", "ADM001", "admin@sgdac.bf", "admin123", "+22670000000", Role.ADMIN, null, null);
        saveUser("Ouédraogo", "Ibrahim", "M", "DIR001", "directeur.general@sgdac.bf", "password123", "+22670010001", Role.DIRECTEUR_GENERAL, dgDir, null);
        saveUser("Sawadogo", "Awa", "F", "SRH001", "srh@sgdac.bf", "password123", "+22670010002", Role.SRH, sa, srhService);
        saveUser("Traoré", "Moussa", "M", "DIR002", "directeur.dfs@sgdac.bf", "password123", "+22670010003", Role.DIRECTEUR, dfs, null);
        saveUser("Compaoré", "Fatimata", "F", "DIR003", "directeur.drs@sgdac.bf", "password123", "+22670010004", Role.DIRECTEUR, drs, null);
        saveUser("Kaboré", "Abdoulaye", "M", "DIR004", "directeur.dle@sgdac.bf", "password123", "+22670010005", Role.DIRECTEUR, dle, null);
        saveUser("Sanou", "Rasmata", "F", "DIR005", "directeur.dpe@sgdac.bf", "password123", "+22670010006", Role.DIRECTEUR, dpe, null);
        saveUser("Oubda", "Pascal", "M", "CS001", "chef.sda@sgdac.bf", "password123", "+22670020001", Role.CHEF_SERVICE, dle, sda);
        saveUser("Zongo", "Alice", "F", "CS002", "chef.sgs@sgdac.bf", "password123", "+22670020002", Role.CHEF_SERVICE, drs, sgs);
        saveUser("Nana", "Boureima", "M", "AG001", "agent.sda1@sgdac.bf", "password123", "+22670030001", Role.AGENT, dle, sda);
        saveUser("Diallo", "Mariam", "F", "AG002", "agent.sgs1@sgdac.bf", "password123", "+22670030002", Role.AGENT, drs, sgs);

        saveUser("DRH_MEF", "Externe", "F", "DRH001", "drh@mef.bf", "password123", "+22670040001", Role.DRH, null, null);
        saveUser("SG_MEF", "Externe", "M", "SG001", "sg@mef.bf", "password123", "+22670040002", Role.SG, null, null);
        saveUser("Ministre_MEF", "Externe", "M", "MIN001", "ministre@mef.bf", "password123", "+22670040003", Role.MINISTRE, null, null);
    }

    private Direction saveDirection(String nom, String abbr, boolean estDirection) {
        Direction dir = new Direction(nom, abbr, estDirection);
        return directionRepository.save(dir);
    }

    private ServiceEntity saveService(String nom, String abbr, Direction dir) {
        ServiceEntity svc = new ServiceEntity(nom, abbr, dir);
        return serviceRepository.save(svc);
    }

    private void saveUser(String nom, String prenom, String sexe, String matricule, String email,
                          String password, String tel, Role role, Direction dir, ServiceEntity svc) {
        Utilisateur user = new Utilisateur();
        user.setNom(nom);
        user.setPrenom(prenom);
        user.setSexe(sexe);
        user.setMatricule(matricule);
        user.setEmail(email);
        user.setMotDePasse(passwordEncoder.encode(password));
        user.setTelephone(tel);
        user.setRole(role);
        user.setDirection(dir);
        user.setService(svc);
        user.setActif(true);
        utilisateurRepository.save(user);
    }
}
