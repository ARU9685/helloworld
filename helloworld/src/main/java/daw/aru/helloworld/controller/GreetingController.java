package daw.aru.helloworld.controller;
import daw.aru.helloworld.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;
import java.util.stream.Collectors;


@Controller
public class GreetingController {
    // Cuando accedamos a esta URL, accederemos a este controlador.
    @GetMapping("/greeting")
    public String userGreeting(Model model) { // Nombre del controlador
        model.addAttribute("message", "¡Bienvenido!"); // Envíamos un String
//message a la plantilla
        User userObject = new User("Amparo", "Amparo@example.com"); // Accedemos al
//modelo para crear un objeto
        model.addAttribute("userObject", userObject); // Envíamos un objeto a la
//plantilla
        return "user-greeting"; // Plantilla que utilizará este controlador
    }

    @GetMapping("/helloworld")
    public String greeting(@RequestParam(required = false) String username, Model
            model) {
        model.addAttribute("message", "Hola " + username);
        return "greeting";
    }

    @GetMapping("/greetings")
    public String greetMultiple(@RequestParam List<String> name, Model model) {
        List<String> mensajes = name.stream()
                .map(n -> "Hola " + n + "!")
                .collect(Collectors.toList());
        model.addAttribute("mensajes", mensajes);
        return "multi-greeting";
    }

}
