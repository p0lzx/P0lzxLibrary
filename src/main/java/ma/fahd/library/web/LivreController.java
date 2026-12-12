package ma.fahd.library.web;

import ma.fahd.library.entities.Livre;
import ma.fahd.library.repositories.LivreRepo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController //n'oublie pas d'ajouter l'annotation rest dans le repository afin d'avoir l'accès BD dans les opérations CRUD MVC
@RequestMapping(value="") //si on veut ajouter au path absolu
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
}
