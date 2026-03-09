import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Pet {
    public String name; 
    public String raca;
    
    public Pet(String name, String raca) {
        this.name = name;
        this.raca = raca;
    }
}

public class Main {
    static String separator = "#######";
    static List<Pet> pets = new ArrayList<Pet>();
    static List<String> racas = new ArrayList<String>();
    static List<String> produto = new ArrayList<String>();
    static Scanner scanne = new Scanner(System.in);
    static Pet newPet = new Pet("", "");
    static boolean repeat = true;

    public static void main(String[] args) {
        int numero = 0;

        while (numero != 3) {
            System.out.println("\n" + "=".repeat(45));
            System.out.println("                   PetShop"); 
            System.out.println("=".repeat(45));
            System.out.println("Seja Bem-vindo! ");
            System.out.println("Qual dessas opções, mais te agradam? ");
            System.out.println("=".repeat(45));
            System.out.println("1 - Cadastrar Pet: ");
            System.out.println("2 - Produtos:  ");
            System.out.println("3 - Sair: ");
            System.out.println("=".repeat(45));
            System.out.print("Qual é a opção de escolha: ");
            
            numero = scanne.nextInt();
            scanne.nextLine();
            
            switch (numero) {
                case 1: novocadastro(); break;
                case 2: produtos(); break;
                case 3: 
                    System.out.println("Saindo... Muito obrigado :) \nVolte sempre!"); 
                    break;
                default:
                    System.out.println(separator);
                    System.out.println(separator + " OPÇÃO INVÁLIDA " + separator);
                    scanne.nextLine();
                    break;
            }
        }
        scanne.close();
    }

    public static void novocadastro() {
        System.out.println(separator + "\nNOVO CADASTRO");
        System.out.print("Nome do novo pet: ");
        newPet.name = scanne.nextLine();

        repeat = true;
        while (repeat) {
            System.out.println("Raça do novo pet:");
            int i = 0;
            for (; i < racas.size(); i++)
                System.out.println("\t" + i + " - " + racas.get(i));
            System.out.println("\t" + i + " - EDITAR RAÇAS");

            int input = lerNumero();
            if (input == i) {
                editarRacas();
            } else if (input < racas.size()) {
                newPet.raca = racas.get(input);
                repeat = false;
                pets.add(new Pet(newPet.name, newPet.raca));
                System.out.println("Pet cadastrado: " + newPet.name);
            } else {
                System.out.println("OPÇÃO INVÁLIDA");
                scanne.nextLine();
            }
        }
    }

    public static int lerNumero() {
        while (true) {
            try {
                System.out.print("Escolha (0-" + (racas.size()) + "): ");
                return Integer.parseInt(scanne.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido!");
            }
        }
    }

    public static void editarRacas() {
        System.out.print("Nova raça: ");
        String novaRaca = scanne.nextLine();
        racas.add(novaRaca);
        System.out.println("Raça '" + novaRaca + "' adicionada!");
    }

    public static void produtos() {
        int opcao;
        do {
            System.out.println("\n=== CATEGORIAS DE PRODUTOS ===");
            System.out.println("=".repeat(40));
            System.out.println("1 - Higiene");
            System.out.println("2 - Brinquedos");
            System.out.println("3 - Remédios");
            System.out.println("4 - Acessórios");
            System.out.println("5 - Roupas");
            System.out.println("6 - Voltar");
            System.out.println("=".repeat(40));
            System.out.print("Escolha uma categoria: ");
            
            opcao = lerNumeroMenu();
            
            switch (opcao) {
                case 1: listarHigiene(); break;
                case 2: listarBrinquedos(); break;
                case 3: listarRemedios(); break;
                case 4: listarAcessorios(); break;
                case 5: listarRoupas(); break; 
                case 6: break;
                default: 
                    System.out.println(separator + " OPÇÃO INVÁLIDA " + separator);
            }
        } while (opcao != 6);
    }

    public static void listarHigiene() {
        System.out.println("\n=== HIGIENE ===");
        System.out.println("-".repeat(25));
        System.out.println("Shampoo Anti-Pulgas - R$28,90");
        System.out.println("Shampoo Hidratante - R$25,50");
        System.out.println("Lenços Umidecidos - R$12,50");
        System.out.println("Sabonete Líquido - R$18,90");
        System.out.println("limpador de orelha - R$35,00");
        System.out.println("Escova de dentes - R$15,00");
        System.out.println("\nPressione Enter para continuar...");
        scanne.nextLine();
    }

    public static void listarBrinquedos() {
        System.out.println("\n=== BRINQUEDOS ===");
        System.out.println("-".repeat(25));
        System.out.println("Mordedor Borracha - R$15,00");
        System.out.println("Bolinha Interativa - R$22,50");
        System.out.println("\nPressione Enter para continuar...");
        scanne.nextLine();
    }

    public static void listarRemedios() {
        System.out.println("\n=== REMÉDIOS ===");
        System.out.println("-".repeat(25));
        System.out.println("Vermífugo - R$45,90");
        System.out.println("Antipulgas - R$89,90");
        System.out.println("Vitamina C - R$39,90");
        System.out.println("\nPressione Enter para continuar...");
        scanne.nextLine();
    }

    public static void listarAcessorios() {
        System.out.println("\n=== ACESSÓRIOS ===");
        System.out.println("-".repeat(25));
        System.out.println("Coleira - R$35,00");
        System.out.println("Cama Pequena - R$89,90");
        System.out.println("\nPressione Enter para continuar...");
        scanne.nextLine();
    }
    public static void listarRoupas(){
        System.out.println("\n === Roupas ===");
        System.out.println("-".repeat(25));
        System.out.println("camisetas simples ou roupas leves - R$25,00");
        System.out.println("moletons e roupas de inverno - R$110,00");
        System.out.println("roupas de marca premium - R$200,00");
    
        scanne.nextLine();
    }

    public static int lerNumeroMenu() {
        while (true) {
            try {
                return Integer.parseInt(scanne.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido!");
            }
        }
    }
}
