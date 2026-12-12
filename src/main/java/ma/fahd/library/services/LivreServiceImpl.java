package ma.fahd.library.services;

import ma.fahd.library.entities.Livre;
import ma.fahd.library.repositories.LivreRepo;
import org.springframework.stereotype.Service;

import java.util.List;

//on utilise service afin de séparer la logique métier(services) de la logique DB(repositories) dans le DAO(repo+services)
//on implémente l'interface voulue avec des overrides qui utilisent des méthodes de repositor (qui sont même emploés dans JPArepo)

@Service
public class LivreServiceImpl implements LivreService {

    private final LivreRepo livreRepo;

    public LivreServiceImpl(LivreRepo livreRepo){
        this.livreRepo = livreRepo; //injection de dépendance par constructeur du repo (afin de faire le lien entre service et repo et utiliser les méthodes repo)
    }

    @Override
    public List<Livre> afficherLivres(){
        return livreRepo.findAll();
    }
}
