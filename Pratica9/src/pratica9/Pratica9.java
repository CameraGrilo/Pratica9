package pratica9;
import java.util.Scanner;
import pratica9.model.*;
public class Pratica9 {


    public static void main(String[] args) {
     Livro livro = new Livro("Cleito","Aventura","Robson");
     Biblioteca Bi = new Biblioteca("Aviaras",24);
     Professor professor = new Professor("Robson",40,"Matematica");
     Universidade uni = new Universidade("Ha",professor,"12ds",24);
     Scanner scanner = new Scanner(System.in);
     
     uni.addProf(professor);
     Bi.addLivro(livro);
     
     System.out.println("Eu fui na " + Bi);
     
     

     System.out.println("Ola, o que você deseja acessar?");
     System.out.println("Digite 1 para a biblioteca");
     System.out.println("Digite 2 para universidade");
     
     String esco = scanner.nextLine();
     
     switch(esco){ 
         case "1":
        System.out.println("Ola, o que você deseja fazer?");
        System.out.println("Digite 1 para adicionar um livro");
        System.out.println("Digite 2 para remover um livro");
        
        String escolha = scanner.nextLine();
        switch(escolha){
        case "1":
        System.out.println("Digite o nome do livro:");
        String nome = scanner.nextLine();

        System.out.println("Digite o gênero do livro:");
            String genero = scanner.nextLine();

            System.out.println("Digite o nome do autor:");
            String autor = scanner.nextLine();

            Livro Liv = new Livro(nome, genero, autor);
            Bi.addLivro(Liv);

            System.out.println("Livro adicionado");
            
            System.out.println(Bi);
        break;
        
        case "2":
         System.out.println("Qual livro você quer remover?");
            String remov = scanner.nextLine();

            boolean removido = Bi.removerLivro(remov);
            if (removido) {
               System.out.println("Livro: " + remov + " foi removido");
             } else {
                System.out.println("Livro: " + remov + " não existe");
             }

            break;
            
            default:
            System.out.println("Coloque uma opcao que exista");

        }
        break;
        
        case "2":
         
        System.out.println("Ola, o que você deseja fazer?");
        System.out.println("Digite 1 para adicionar um professor");
        System.out.println("Digite 2 para remover um prefessor");
        
        String esc = scanner.nextLine();
        switch(esc){
        case "1":
        System.out.println("Digite o nome do Professor:");
        String nome = scanner.nextLine();

        System.out.println("Digite o idade do professor:");
            int idade = Integer.parseInt(scanner.nextLine());

            System.out.println("Digite o materia do professor:");
            String mate = scanner.nextLine();

            Professor prof = new Professor(nome, idade, mate);
            uni.addProf(prof);

            System.out.println("Professor adicionado");
            
            System.out.println(uni);
        break;
        
        case "2":
         System.out.println("Qual professor você quer remover?");
            String remov = scanner.nextLine();

            boolean removido = Bi.removerLivro(remov);
            if (removido) {
               System.out.println("O professor: " + remov + " foi removido");
             } else {
                System.out.println("O professor: " + remov + " não existe");
             }

            break;
            
            default:
            System.out.println("Coloque uma opcao que exista");
        }
             
         break;
        
         default:
             System.out.println("Coloque uma opcao que exista");
    }
}
    
}
