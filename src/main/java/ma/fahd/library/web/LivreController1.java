package ma.fahd.library.web;

import ma.fahd.library.entities.Livre;
import ma.fahd.library.repositories.LivreRepo;
import org.hibernate.annotations.View;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.Mapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller//Controller suggested by DispatcherServlet
public class LivreController1 {
    @RequestMapping(path="/cocos", method= RequestMethod.GET) // HandlerMapping (with path or value -- same thing)
    @ResponseBody // ViewResolver
    public String coucou(){
        return "Hello";
    }

    LivreRepo livreRepo;
    public LivreController1(LivreRepo livreRepo1){this.livreRepo=livreRepo1;}

    @RequestMapping(path="book1",method=RequestMethod.GET)
    public List<Livre> touslivres(){
        return livreRepo.findAll();
    }

}
