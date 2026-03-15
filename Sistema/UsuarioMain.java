package Sistema;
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

public class UsuarioMain {
    static String separator = "#######";
    static List<Pet> pets = new ArrayList<>();
    static List<String> racas = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static boolean repeat = true;
    
    static {
        racas.add("Salsicha");
        racas.add("Pastor alemao");
        racas.add("Vira-lata");
        racas.add("Shih Tzu");
    }

    public static void main(String[] args) {
        if (!fazerLogin()) {
            System.out.println("Acesso negado!");
            return;
        }
        
        menuAdmin();
        scanner.close();
    }
    
    static boolean fazerLogin() {
        List<Usuario> usuarios = new ArrayList<>();
        usuarios.add(new Usuario("joao", "123"));
        usuarios.add(new Usuario("Yuri", "000"));
        
        System.out.print("Login ADMIN: ");
        String login = scanner.nextLine();
        System.out.print("Senha ADMIN: ");
        String senha = scanner.nextLine();
        
        for (Usuario u : usuarios) {
            if (u.autenticar(login, senha)) {
                System.out.println("Admin logado com sucesso!");
                return true;
            }
        }
        return false;
    }
    
    static void menuAdmin() {
        int opcao;
        do {
            System.out.println("\n" + "=".repeat(45));
            System.out.println("                PAINEL ADMIN PETSHOP");
            System.out.println("=".repeat(45));
            System.out.println("1 - Cadastrar Pet");
            System.out.println("2 - Listar Pets (" + pets.size() + ")");
            System.out.println("3 - Editar Racas");
            System.out.println("4 - Remover Pet");
            System.out.println("5 - Sair");
            System.out.println("=".repeat(45));
            System.out.print("Opcao: ");
            
            opcao = lerNumero();
            scanner.nextLine();
            
            switch (opcao) {
                case 1: novocadastro(); break;
                case 2: listarPets(); break;
                case 3: editarRacas(); break;
                case 4: removerPet(); break;
                case 5: System.out.println("Logout!"); break;
                default: System.out.println("Opcao invalida!");
            }
        } while (opcao != 5);
    }
    
    static void novocadastro() {
        if (pets.size() >= 50) {
            System.out.println("Limite máximo atingido!");
            return;
        }
        
        System.out.println(separator + " NOVO CADASTRO");
        System.out.print("Nome do pet: ");
        String nomePet = scanner.nextLine();

        repeat = true;
        while (repeat) {
            System.out.println("Escolha a raca:");
            int i = 0;
            for (; i < racas.size(); i++) {
                System.out.println("\t" + i + " - " + racas.get(i));
            }
            System.out.println("\t" + i + " - NOVA RACA");

            int input = lerNumero();
            if (input == i) {
                editarRacas();
            } else if (input >= 0 && input < racas.size()) {
                pets.add(new Pet(nomePet, racas.get(input)));
                System.out.println("Pet '" + nomePet + "' cadastrado!");
                repeat = false;
            } else {
                System.out.println("Opcao inválida!");
            }
        }
    }
    
    static int lerNumero() {
        while (true) {
            try {
                System.out.print("Digite: ");
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Numero inválido!");
            }
        }
    }
    
    static void editarRacas() {
        System.out.print("Nova raca: ");
        String novaRaca = scanner.nextLine();
        racas.add(novaRaca);
        System.out.println("Raca '" + novaRaca + "' adicionada!");
    }
    
    static void listarPets() {
        System.out.println("\nPETS CADASTRADOS (" + pets.size() + "):");
        if (pets.isEmpty()) {
            System.out.println("Nenhum pet cadastrado.");
        } else {
            for (int i = 0; i < pets.size(); i++) {
                System.out.println((i+1) + ". " + pets.get(i).name + " - " + pets.get(i).raca);
            }
        }
        System.out.println("Pressione Enter...");
        scanner.nextLine();
    }
    
    static void removerPet() {
        listarPets();
        System.out.print("Digite o numero do pet para remover: ");
        int index = lerNumero() - 1;
        
        if (index >= 0 && index < pets.size()) {
            String nomeRemovido = pets.get(index).name;
            pets.remove(index);
            System.out.println("Pet '" + nomeRemovido + "' removido!");
        } else {
            System.out.println("Numero inválido!");
        }
        scanner.nextLine();
    }
}
