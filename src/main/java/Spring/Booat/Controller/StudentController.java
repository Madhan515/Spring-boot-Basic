package Spring.Booat.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class StudentController{

    @GetMapping ("/come")
    public String name(){
        return"welcome to Spring Boat";
    }

    @GetMapping ("/about")
    public String Details(){
        return"I'm Madhankumar S from CSE Department,i'm intrested to Study for java and Spring boat Development";
    }
}