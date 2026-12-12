//JPA: interface between Java objects and relational databases that lets us work with databases in a more object-oriented manner
//Spring Data JPA: module that uses JPA
//H8: implementation of JPA and type of DB -- H8 implements JPA

package ma.fahd.library;

import lombok.AllArgsConstructor;
import ma.fahd.library.entities.Document;
import ma.fahd.library.entities.Livre;
import ma.fahd.library.repositories.DocumentRepo;
import ma.fahd.library.repositories.LivreRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import javax.print.Doc;

@SpringBootApplication // re-explanation
@AllArgsConstructor // only needed constructor since spring knows which constructor to use when instantiating objects
public class LibraryApplication implements CommandLineRunner {
    private final DocumentRepo documentRepo; //CLR executes the code after spring started and implements is for run method
    //@Autowired // ik that this automates the DI process -- but how ? and more infos if available -- IDE said that it's not recommended in this case
    //it's not recommended since constructor injection is a better alternative (also using ONLY @AllArgsConstructor)
    LivreRepo livreRepo;

    public static void main(String[] args) {
        SpringApplication.run(LibraryApplication.class, args);
    }

    @Override // large-scale projects
    public void run(String... args){
        Livre livre1 = new Livre();
        livre1.setTitre("Contrat Social");
        livreRepo.save(livre1); //saving the object into DB -- JPA converts entity obj to insert HQL query
        System.out.println("Saved successfuully");
        Document s1 = new Document();
        s1.setTitre("Liber Primus");
        documentRepo.save(s1);
    }

//    @Bean // short-term / test
//    public CommandLineRunner load(LivreRepo l){
//        return args -> {
//            l.save(new Livre(1L, "Traité TP"));
//            System.out.println("Saved successfuully");
//        };
//    }


}
