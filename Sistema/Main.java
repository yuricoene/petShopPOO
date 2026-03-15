package Sistema;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Pet {
    public String name; 
    public String raca;
    public int idade;
    public double peso; 
    
    public Pet(String name, String raca, int idade, double peso) {
        this.name = name;
        this.raca = raca;
        this.idade = idade; 
        this.peso = peso;

    }
}

class ItemCarrinho {
    String descricao; 
    double valor; 
    
    ItemCarrinho(String descricao, double valor) {
        this.descricao = descricao; 
        this.valor = valor; 
    }
}

public class Main {
    static String separator = "#######";
    static List<Pet> pets = new ArrayList<>();
    static List<String> racas = new ArrayList<>();
    static List<ItemCarrinho> carrinho = new ArrayList<>();
    static double totalCarrinho = 0.0;
    static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        int numero = 0;
        
        while (numero != 8) {
            System.out.println("\n" + "=".repeat(45));
            System.out.println("                    PetShop"); 
            System.out.println("=".repeat(45));
            System.out.println("Carrinho: R$" + String.format("%.2f", totalCarrinho));
            System.out.println("1 - Banho e Tosa    2 - Banho");
            System.out.println("3 - Tosa            4 - Tosa Higienica");
            System.out.println("5 - Produtos        6 - Carrinho");
            System.out.println("7 - Frete           8 - Sair");
            System.out.println("=".repeat(45));
            System.out.print("Escolha: ");
            
            numero = lerNumeroMenu();
            
            switch (numero) {
                case 1: banhoETosa(); break;
                case 2: banho(); break;
                case 3: Tosa(); break;
                case 4: TosaHigienica(); break;
                case 5: produtos(); break;
                case 6: mostrarCarrinho(); break;
                case 7: frete(); break;
                case 8: System.out.println("Obrigado! Volte sempre!"); break;
                default: System.out.println(separator + " OPCAO INVALIDA " + separator);
            }
        }
        scanner.close();
    }
    
    static void adicionarAoCarrinho(String descricao, double valor) {
        carrinho.add(new ItemCarrinho(descricao, valor));
        totalCarrinho += valor;
        System.out.println("'" + descricao + "' adicionado! Total: R$" + String.format("%.2f", totalCarrinho));
    }
    
    static void mostrarCarrinho() {
        if (carrinho.isEmpty()) {
            System.out.println("Carrinho vazio");
        } else {
            System.out.println("\n Carrinho(" + carrinho.size() + " itens):");
            for (int i = 0; i < carrinho.size(); i++) {
                System.out.println((i+1) + ". " + carrinho.get(i).descricao + 
                                " - R$" + String.format("%.2f", carrinho.get(i).valor));
            }
            System.out.println("Total: R$" + String.format("%.2f", totalCarrinho));
            pagar();
        }
        System.out.println("Pressione ENTER para continuar...");
        scanner.nextLine();
    }
    
    static void pagar() {
        System.out.println("1-Dinheiro 2-Cartão 3-Pix");
        System.out.println("Pix: coenelaray@gmail.com");
        int forma = lerNumeroMenu();
        carrinho.clear();
        totalCarrinho = 0;
        System.out.println("Pagamento finalizado!");
    }
    
    public static void banhoETosa(){
        int opcao1;
        do{
            System.out.println("=".repeat(45)); 
            System.out.println("1-Grande(R$120) 2-Medio(R$100) 3-Pequeno(R$80) 4-Voltar");
            opcao1 = lerNumeroMenu();
            switch (opcao1) {
                case 1: adicionarAoCarrinho("Banho+Tosa Grande  - acima de 25 kg", 120.00); break;
                case 2: adicionarAoCarrinho("Banho+Tosa Médio   - 10 kg a 25 kg", 100.00); break; 
                case 3: adicionarAoCarrinho("Banho+Tosa Pequeno - até 10 kg", 80.00); break;
                case 4: return;
                default: System.out.println(separator + " Opção Inválida " + separator); break;
            }
        }while(opcao1 != 4); 
    }
    
    public static void banho(){
        int opcao2;
        do{
            System.out.println("=".repeat(45)); 
            System.out.println("1-Grande(R$60) 2-Médio(R$50) 3-Pequeno(R$40) 4-Voltar");
            opcao2 = lerNumeroMenu();
            switch (opcao2) {
                case 1: adicionarAoCarrinho("Banho pet Grande  - acima de 25 kg", 60.00); break;
                case 2: adicionarAoCarrinho("Banho pet Médio   - 10 kg a 25 kg", 50.00); break; 
                case 3: adicionarAoCarrinho("Banho pet Pequeno - até 10 kg", 40.00); break;
                case 4: return;
                default: System.out.println(separator + " Opção inválida " + separator); break;
            }
        }while(opcao2 != 4); 
    }
    
    public static void Tosa(){
        int opcao3;
        do{
            System.out.println("=".repeat(45)); 
            System.out.println("1-Grande(R$60) 2-Médio(R$50) 3-Pequeno(R$40) 4-Voltar");
            opcao3 = lerNumeroMenu();
            switch (opcao3) {
                case 1: adicionarAoCarrinho("Tosa Grande  - acima de 25 kg", 60.00); break;
                case 2: adicionarAoCarrinho("Tosa Medio   - 10 kg a 25 kg", 50.00); break; 
                case 3: adicionarAoCarrinho("Tosa Pequeno - até 10 kg", 40.00); break;
                case 4: return;
                default: System.out.println(separator + " Opção Inválida " + separator); break;
            }
        }while(opcao3 != 4); 
    }
    
    public static void TosaHigienica(){
        int opcao4;
        do{
            System.out.println("=".repeat(45)); 
            System.out.println("1-Grande(R$20) 2-Médio(R$15) 3-Pequeno(R$15) 4-Voltar");
            opcao4 = lerNumeroMenu();
            switch (opcao4) {
                case 1: adicionarAoCarrinho("Tosa Higienica Grande  - acima de 25 kg", 20.00); break;
                case 2: adicionarAoCarrinho("Tosa Higienica Médio   - 10 kg a 25 kg", 15.00); break; 
                case 3: adicionarAoCarrinho("Tosa Higienica Pequeno - até 10 kg", 15.00); break;
                case 4: return;
                default: System.out.println(separator + " Opção inválida " + separator); break;
            }
        }while(opcao4 != 4); 
    }
    
    public static void produtos() {
        int opcao5;
        do {
            System.out.println("=".repeat(45));
            System.out.println("1 - Ração - R$ 20.00");
            System.out.println("2 - Shampoo - R$ 15.00");
            System.out.println("3 - Petisco - R$ 15.00");
            System.out.println("4 - Coleira - R$ 20.00");
            System.out.println("5 - Bolinha - R$ 10.00");
            System.out.println("6 - Mordedor - R$ 20.00");
            System.out.println("7 - Escova - R$ 15.00");
            System.out.println("8 - Roupa simples - R$ 25.00");
            System.out.println("9 - Tapete higiênico - R$ 30.00");
            System.out.println("10 - Voltar");
            opcao5 = lerNumeroMenu();
            switch (opcao5) {
                case 1: adicionarAoCarrinho("Ração", 20.00); break;
                case 2: adicionarAoCarrinho("Shampoo", 15.00); break; 
                case 3: adicionarAoCarrinho("Petisco", 15.00); break;
                case 4: adicionarAoCarrinho("Coleira", 20.00); break;
                case 5: adicionarAoCarrinho("Bolinha", 10.00); break; 
                case 6: adicionarAoCarrinho("Mordedor", 20.00); break;
                case 7: adicionarAoCarrinho("Escova", 15.00); break;
                case 8: adicionarAoCarrinho("Roupa simples", 25.00); break; 
                case 9: adicionarAoCarrinho("Tapete higiênico", 30.00); break;
                case 10: return;
                default: System.out.println(separator + " Opção inválida " + separator); break;
            }
        } while(opcao5 != 10);
    }
    
    public static void frete(){
        System.out.println("Deseja buscar o pet?");
        System.out.println("1 - Sim (R$10,00)");
        System.out.println("2 - Não");
        int frete = lerNumeroMenu();
        if (frete == 1) {
            adicionarAoCarrinho("Frete: ", 10.00);
        }
    }
    
    public static int lerNumeroMenu() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero valido!");
            }
        }
    }
}
