package com.java.exerciciosweb03;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class PageController {
    


    @GetMapping("/inicio")
    public String inicio(Model model) {
        model.addAttribute("titulo", "Minha primeira página dinâmica");
        return "inicio";
    }

     @GetMapping("/mensagem")
    public String mensagem(Model model) {
        model.addAttribute("autor", "João");
        model.addAttribute("texto", "Bem-vindo ao Spring Boot com Thymeleaf!");
        return "mensagem";
    }

    @GetMapping("/aluno")
public String aluno(Model model) {
    model.addAttribute("nome", "James");
    model.addAttribute("idade", 27);
    model.addAttribute("curso", "Java Web");

    return "aluno";

    // A página HTML não precisa ser alterada porque ela utiliza
    // os nomes das variáveis (${nome}, ${idade} e ${curso}).
    // Os valores reais são definidos aqui no controller e enviados
    // para a página através do objeto Model.

    }

    @GetMapping("/produto-destaque")
    public String produtodestaque(Model model) {
    String nome = "Notebook";
    double preco = 1500.00;
    int quantidade = 15;

    double total = preco * quantidade;


        model.addAttribute("nome", nome);
        model.addAttribute("preço", preco); 
        model.addAttribute("quantidade", quantidade);
        model.addAttribute("total", total);



        return "produto";


    }

    @GetMapping("/status")
    public String status(Model model) {
        model.addAttribute("sistema", "Aplicação em execução");
        model.addAttribute("porta", "8080");
        

        return "status";
    }

    @GetMapping("/")
     public String index(Model model) {
        model.addAttribute("titulo", "Mini Aplicação de Apresentação");
        return "index";


    }


    @GetMapping("/estatica")
     public String estatica() {
     return "estatica";

     }

@GetMapping("/dinamica")
     public String dinamica(Model model) {
        model.addAttribute("titulo", "Bem vindo à página dinamica");
        model.addAttribute("mensagem", "Esta é uma página dinamica");
        return "dinamica";

        //A página estática possui valores fixos escritos diretamente no HTML,
        // o conteúdo não muda sem alterar o arquivo.
        //  Já a página dinâmica recebe os dados através do Model no controller, 
        // permitindo que o mesmo HTML seja reutilizado com diferentes valores enviados pelo Java, sem alterar o arquivo HTML.

     }

      @GetMapping("/perfil")
    public String perfil(Model model) {
        model.addAttribute("nome", "James");
        model.addAttribute("idade", 32);
        model.addAttribute("curso", "Java Web");

        return "perfil";
    }

    @GetMapping("/curso")
    public String curso(Model model) {
        model.addAttribute("nomeCurso", "Java Web com Spring Boot");
        model.addAttribute("cargaHoraria", 480);
        model.addAttribute("tecnologia", "Spring Boot");

        return "curso";
    }

     


   

}