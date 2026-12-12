package ma.fahd.library.web;

import ma.fahd.library.entities.Livre;
import ma.fahd.library.repositories.LivreRepo;
import ma.fahd.library.services.LivreService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //n'oublie pas d'ajouter l'annotation rest dans le repository afin d'avoir l'accès BD dans les opérations CRUD MVC
@RequestMapping(value="") //autre handlermapping si on veut ajouter au path absolu
public class LivreController {
    //@RequestMapping(path="/coco",method=RequestMethod.GET) // la syntaxe handlermapping complète
    @GetMapping("/coco") // Handlermapping avec méthode
    public String coucou(){
        return "Hello";
    }

    LivreRepo livreRepo;

    public LivreController(LivreRepo livreRepo){this.livreRepo=livreRepo;} //constructor DI

    @GetMapping(value="/books")
    public List<Livre> livreList(){
        return livreRepo.findAll();
    }

    @PostMapping(value="livre/{id}")
    public void ajouterlivre(@PathVariable Long id){ // indiquer l'id du livre(variable) comme paramètre de la méthode -- pathvariable
        Livre livre = new Livre();
        livre.setIsbn(id);
        livreRepo.save(livre); //sans usage de service
        //comment utiliser le service LivreService ds ce cas -- à ne pas trop détailler
    }
    @GetMapping(value="/search")
    public Livre chercherlivre(@RequestParam String titre){
        return livreRepo.findByTitre(titre);
    }
}
